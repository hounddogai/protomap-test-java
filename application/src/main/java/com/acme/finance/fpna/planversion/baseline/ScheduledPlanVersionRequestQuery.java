package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled plan version requests. Empty fields match all. */
public record ScheduledPlanVersionRequestQuery(
        String source,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(ScheduledPlanVersionRequest item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<ScheduledPlanVersionRequest> apply(List<ScheduledPlanVersionRequest> items) {
        List<ScheduledPlanVersionRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
