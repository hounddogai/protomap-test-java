package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card entries. Empty fields match all. */
public record PurchaseCardEntryQuery(String region, int minVersion, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardEntry item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardEntry> apply(List<PurchaseCardEntry> items) {
        List<PurchaseCardEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
