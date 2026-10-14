package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global statutory return metrics. Empty fields match all. */
public record GlobalStatutoryReturnMetricQuery(String segment, int minRetries, List<String> statuses, int limit) {
    public boolean matches(GlobalStatutoryReturnMetric item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalStatutoryReturnMetric> apply(List<GlobalStatutoryReturnMetric> items) {
        List<GlobalStatutoryReturnMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
