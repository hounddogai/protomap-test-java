package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual schedule metrics. Empty fields match all. */
public record ManualScheduleMetricQuery(String country, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(ManualScheduleMetric item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualScheduleMetric> apply(List<ManualScheduleMetric> items) {
        List<ManualScheduleMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
