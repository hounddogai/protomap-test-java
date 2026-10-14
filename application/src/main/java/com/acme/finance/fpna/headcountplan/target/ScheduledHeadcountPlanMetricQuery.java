package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled headcount plan metrics. Empty fields match all. */
public record ScheduledHeadcountPlanMetricQuery(
        String segment,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(ScheduledHeadcountPlanMetric item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledHeadcountPlanMetric> apply(List<ScheduledHeadcountPlanMetric> items) {
        List<ScheduledHeadcountPlanMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
