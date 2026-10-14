package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects vendor spend windows. Empty fields match all. */
public record VendorSpendWindowQuery(String title, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(VendorSpendWindow item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<VendorSpendWindow> apply(List<VendorSpendWindow> items) {
        List<VendorSpendWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
