package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy scenario schedules. Empty fields match all. */
public record LegacyScenarioScheduleQuery(String category, double minAmount, List<String> statuses, int limit) {
    public boolean matches(LegacyScenarioSchedule item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyScenarioSchedule> apply(List<LegacyScenarioSchedule> items) {
        List<LegacyScenarioSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
