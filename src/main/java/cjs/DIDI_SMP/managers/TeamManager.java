package cjs.DIDI_SMP.managers;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class TeamManager {

    // 팀 이름, 팀원 UUID 목록
    private final Map<String, Set<UUID>> teams = new HashMap<>();
    // 플레이어 UUID, 속한 팀 이름
    private final Map<UUID, String> playerTeams = new HashMap<>();

    public boolean createTeam(Player leader, String teamName) {
        if (teams.containsKey(teamName) || playerTeams.containsKey(leader.getUniqueId())) {
            return false; // 이미 존재하는 팀 이름이거나 플레이어가 이미 팀에 속해 있음
        }
        Set<UUID> members = new HashSet<>();
        members.add(leader.getUniqueId());
        teams.put(teamName, members);
        playerTeams.put(leader.getUniqueId(), teamName);
        return true;
    }

    public void disbandTeam(String teamName) {
        Set<UUID> members = teams.remove(teamName);
        if (members != null) {
            for (UUID memberId : members) {
                playerTeams.remove(memberId);
            }
        }
    }

    public void addPlayerToTeam(Player player, String teamName) {
        teams.get(teamName).add(player.getUniqueId());
        playerTeams.put(player.getUniqueId(), teamName);
    }

    public void removePlayerFromTeam(Player player) {
        String teamName = playerTeams.remove(player.getUniqueId());
        if (teamName != null) {
            Set<UUID> members = teams.get(teamName);
            members.remove(player.getUniqueId());
            if (members.isEmpty()) { // 마지막 팀원이 나가면 팀 해체
                disbandTeam(teamName);
            }
        }
    }

    public boolean areInSameTeam(Player p1, Player p2) {
        String team1 = playerTeams.get(p1.getUniqueId());
        String team2 = playerTeams.get(p2.getUniqueId());
        return team1 != null && team1.equals(team2);
    }

    public String getTeam(Player player) {
        return playerTeams.get(player.getUniqueId());
    }
}