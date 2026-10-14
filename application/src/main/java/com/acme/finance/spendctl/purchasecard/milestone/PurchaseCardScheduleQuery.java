package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card schedules. Empty fields match all. */
public record PurchaseCardScheduleQuery(String region, double minScore, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardSchedule item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<PurchaseCardSchedule> apply(List<PurchaseCardSchedule> items) {
        List<PurchaseCardSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
