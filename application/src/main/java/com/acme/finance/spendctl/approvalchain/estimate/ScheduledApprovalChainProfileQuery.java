package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled approval chain profiles. Empty fields match all. */
public record ScheduledApprovalChainProfileQuery(String region, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(ScheduledApprovalChainProfile item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledApprovalChainProfile> apply(List<ScheduledApprovalChainProfile> items) {
        List<ScheduledApprovalChainProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
