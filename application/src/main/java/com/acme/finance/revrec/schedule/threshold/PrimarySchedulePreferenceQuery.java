package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary schedule preferences. Empty fields match all. */
public record PrimarySchedulePreferenceQuery(String country, double minAmount, List<String> statuses, int limit) {
    public boolean matches(PrimarySchedulePreference item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<PrimarySchedulePreference> apply(List<PrimarySchedulePreference> items) {
        List<PrimarySchedulePreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
