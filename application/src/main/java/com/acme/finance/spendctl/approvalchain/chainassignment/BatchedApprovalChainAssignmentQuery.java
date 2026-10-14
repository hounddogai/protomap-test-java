package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched approval chain assignments. Empty fields match all. */
public record BatchedApprovalChainAssignmentQuery(String segment, int minRetries, List<String> statuses, int limit) {
    public boolean matches(BatchedApprovalChainAssignment item) {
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

    public List<BatchedApprovalChainAssignment> apply(List<BatchedApprovalChainAssignment> items) {
        List<BatchedApprovalChainAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
