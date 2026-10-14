package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered vendor spend thresholds. Empty fields match all. */
public record TieredVendorSpendThresholdQuery(String name, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(TieredVendorSpendThreshold item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredVendorSpendThreshold> apply(List<TieredVendorSpendThreshold> items) {
        List<TieredVendorSpendThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
