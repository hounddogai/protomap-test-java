package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain assignments. Empty fields match all. */
public record ApprovalChainAssignmentQuery(String title, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainAssignment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainAssignment> apply(List<ApprovalChainAssignment> items) {
        List<ApprovalChainAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
