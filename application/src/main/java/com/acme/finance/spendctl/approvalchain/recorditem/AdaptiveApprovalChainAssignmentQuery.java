package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive approval chain assignments. Empty fields match all. */
public record AdaptiveApprovalChainAssignmentQuery(String name, double minMargin, List<String> statuses, int limit) {
    public boolean matches(AdaptiveApprovalChainAssignment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveApprovalChainAssignment> apply(List<AdaptiveApprovalChainAssignment> items) {
        List<AdaptiveApprovalChainAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
