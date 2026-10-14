package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain adjustments. Empty fields match all. */
public record ApprovalChainAdjustmentQuery(String source, int minRevision, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainAdjustment item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainAdjustment> apply(List<ApprovalChainAdjustment> items) {
        List<ApprovalChainAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
