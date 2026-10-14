package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global approval chain allocations. Empty fields match all. */
public record GlobalApprovalChainAllocationQuery(String title, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(GlobalApprovalChainAllocation item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalApprovalChainAllocation> apply(List<GlobalApprovalChainAllocation> items) {
        List<GlobalApprovalChainAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
