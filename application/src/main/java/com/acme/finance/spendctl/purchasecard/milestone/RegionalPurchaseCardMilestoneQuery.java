package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional purchase card milestones. Empty fields match all. */
public record RegionalPurchaseCardMilestoneQuery(
        String unit,
        double minInterestRate,
        List<String> statuses,
        int limit) {
    public boolean matches(RegionalPurchaseCardMilestone item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalPurchaseCardMilestone> apply(List<RegionalPurchaseCardMilestone> items) {
        List<RegionalPurchaseCardMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
