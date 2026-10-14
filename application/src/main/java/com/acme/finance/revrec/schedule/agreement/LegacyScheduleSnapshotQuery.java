package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy schedule snapshots. Empty fields match all. */
public record LegacyScheduleSnapshotQuery(String country, double minBudget, List<String> statuses, int limit) {
    public boolean matches(LegacyScheduleSnapshot item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyScheduleSnapshot> apply(List<LegacyScheduleSnapshot> items) {
        List<LegacyScheduleSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
