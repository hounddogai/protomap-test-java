package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled approval chain overrides. Empty fields match all. */
public record ScheduledApprovalChainOverrideQuery(String label, int minPriority, List<String> statuses, int limit) {
    public boolean matches(ScheduledApprovalChainOverride item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledApprovalChainOverride> apply(List<ScheduledApprovalChainOverride> items) {
        List<ScheduledApprovalChainOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
