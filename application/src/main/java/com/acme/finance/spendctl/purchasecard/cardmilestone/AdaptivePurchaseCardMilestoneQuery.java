package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive purchase card milestones. Empty fields match all. */
public record AdaptivePurchaseCardMilestoneQuery(
        String category,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(AdaptivePurchaseCardMilestone item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptivePurchaseCardMilestone> apply(List<AdaptivePurchaseCardMilestone> items) {
        List<AdaptivePurchaseCardMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
