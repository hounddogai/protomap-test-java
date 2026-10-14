package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects vendor spend adjustments. Empty fields match all. */
public record VendorSpendAdjustmentQuery(String title, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(VendorSpendAdjustment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<VendorSpendAdjustment> apply(List<VendorSpendAdjustment> items) {
        List<VendorSpendAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
