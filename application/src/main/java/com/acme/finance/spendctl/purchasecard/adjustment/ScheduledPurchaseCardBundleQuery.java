package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled purchase card bundles. Empty fields match all. */
public record ScheduledPurchaseCardBundleQuery(String unit, int minRevision, List<String> statuses, int limit) {
    public boolean matches(ScheduledPurchaseCardBundle item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledPurchaseCardBundle> apply(List<ScheduledPurchaseCardBundle> items) {
        List<ScheduledPurchaseCardBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
