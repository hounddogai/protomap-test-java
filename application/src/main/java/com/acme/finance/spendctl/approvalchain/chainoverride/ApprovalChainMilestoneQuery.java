package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain milestones. Empty fields match all. */
public record ApprovalChainMilestoneQuery(String unit, double minScore, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainMilestone item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainMilestone> apply(List<ApprovalChainMilestone> items) {
        List<ApprovalChainMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
