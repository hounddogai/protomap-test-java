package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual scenario schedules. Empty fields match all. */
public record ManualScenarioScheduleQuery(String locale, double minWeight, List<String> statuses, int limit) {
    public boolean matches(ManualScenarioSchedule item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualScenarioSchedule> apply(List<ManualScenarioSchedule> items) {
        List<ManualScenarioSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
