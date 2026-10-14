package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback vendor spend segments. Empty fields match all. */
public record FallbackVendorSpendSegmentQuery(String country, double minExposure, List<String> statuses, int limit) {
    public boolean matches(FallbackVendorSpendSegment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackVendorSpendSegment> apply(List<FallbackVendorSpendSegment> items) {
        List<FallbackVendorSpendSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
