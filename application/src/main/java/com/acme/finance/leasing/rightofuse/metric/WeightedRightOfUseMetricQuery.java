package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted right of use metrics. Empty fields match all. */
public record WeightedRightOfUseMetricQuery(String segment, double minScore, List<String> statuses, int limit) {
    public boolean matches(WeightedRightOfUseMetric item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedRightOfUseMetric> apply(List<WeightedRightOfUseMetric> items) {
        List<WeightedRightOfUseMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
