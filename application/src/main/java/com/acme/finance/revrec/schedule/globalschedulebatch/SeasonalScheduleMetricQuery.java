package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal schedule metrics. Empty fields match all. */
public record SeasonalScheduleMetricQuery(String source, int minLimit, List<String> statuses, int limit) {
    public boolean matches(SeasonalScheduleMetric item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalScheduleMetric> apply(List<SeasonalScheduleMetric> items) {
        List<SeasonalScheduleMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
