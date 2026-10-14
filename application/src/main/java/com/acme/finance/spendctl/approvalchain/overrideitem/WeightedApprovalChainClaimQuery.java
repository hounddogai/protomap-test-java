package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted approval chain claims. Empty fields match all. */
public record WeightedApprovalChainClaimQuery(String title, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(WeightedApprovalChainClaim item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedApprovalChainClaim> apply(List<WeightedApprovalChainClaim> items) {
        List<WeightedApprovalChainClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
