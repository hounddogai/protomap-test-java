package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict purchase card schedules. Empty fields match all. */
public record StrictPurchaseCardScheduleQuery(String channel, double minWeight, List<String> statuses, int limit) {
    public boolean matches(StrictPurchaseCardSchedule item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictPurchaseCardSchedule> apply(List<StrictPurchaseCardSchedule> items) {
        List<StrictPurchaseCardSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
