package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain checkpoints. Empty fields match all. */
public record ApprovalChainCheckpointQuery(String source, int minPriority, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainCheckpoint item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<ApprovalChainCheckpoint> apply(List<ApprovalChainCheckpoint> items) {
        List<ApprovalChainCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
