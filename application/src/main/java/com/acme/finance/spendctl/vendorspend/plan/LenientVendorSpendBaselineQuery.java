package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient vendor spend baselines. Empty fields match all. */
public record LenientVendorSpendBaselineQuery(String segment, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(LenientVendorSpendBaseline item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<LenientVendorSpendBaseline> apply(List<LenientVendorSpendBaseline> items) {
        List<LenientVendorSpendBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
