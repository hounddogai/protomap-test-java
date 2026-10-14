package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched approval chain cycles. Empty fields match all. */
public record BatchedApprovalChainCycleQuery(String category, int minSequence, List<String> statuses, int limit) {
    public boolean matches(BatchedApprovalChainCycle item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedApprovalChainCycle> apply(List<BatchedApprovalChainCycle> items) {
        List<BatchedApprovalChainCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
