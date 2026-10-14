package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual nexus schedules. Empty fields match all. */
public record ManualNexusScheduleQuery(String category, double minRate, List<String> statuses, int limit) {
    public boolean matches(ManualNexusSchedule item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualNexusSchedule> apply(List<ManualNexusSchedule> items) {
        List<ManualNexusSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
