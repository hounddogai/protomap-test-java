package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling vendor spend baselines. Empty fields match all. */
public record RollingVendorSpendBaselineQuery(String title, double minAmount, List<String> statuses, int limit) {
    public boolean matches(RollingVendorSpendBaseline item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingVendorSpendBaseline> apply(List<RollingVendorSpendBaseline> items) {
        List<RollingVendorSpendBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
