package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary approval chain assignments. Empty fields match all. */
public record PrimaryApprovalChainAssignmentQuery(
        String unit,
        int minDurationMinutes,
        List<String> statuses,
        int limit) {
    public boolean matches(PrimaryApprovalChainAssignment item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryApprovalChainAssignment> apply(List<PrimaryApprovalChainAssignment> items) {
        List<PrimaryApprovalChainAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
