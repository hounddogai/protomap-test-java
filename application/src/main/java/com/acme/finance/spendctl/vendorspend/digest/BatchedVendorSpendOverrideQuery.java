package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched vendor spend overrides. Empty fields match all. */
public record BatchedVendorSpendOverrideQuery(String category, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(BatchedVendorSpendOverride item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedVendorSpendOverride> apply(List<BatchedVendorSpendOverride> items) {
        List<BatchedVendorSpendOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
