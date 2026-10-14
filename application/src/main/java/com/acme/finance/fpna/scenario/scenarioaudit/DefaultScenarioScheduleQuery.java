package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default scenario schedules. Empty fields match all. */
public record DefaultScenarioScheduleQuery(String country, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(DefaultScenarioSchedule item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultScenarioSchedule> apply(List<DefaultScenarioSchedule> items) {
        List<DefaultScenarioSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
