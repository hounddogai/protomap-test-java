package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal receipt plans. Empty fields match all. */
public record SeasonalReceiptPlanQuery(String title, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(SeasonalReceiptPlan item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalReceiptPlan> apply(List<SeasonalReceiptPlan> items) {
        List<SeasonalReceiptPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
