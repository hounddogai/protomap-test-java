package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain claims. Empty fields match all. */
public record ApprovalChainClaimQuery(String label, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainClaim item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainClaim> apply(List<ApprovalChainClaim> items) {
        List<ApprovalChainClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
