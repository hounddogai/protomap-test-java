package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped vendor spend summaries. Empty fields match all. */
public record CappedVendorSpendSummaryQuery(String region, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(CappedVendorSpendSummary item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedVendorSpendSummary> apply(List<CappedVendorSpendSummary> items) {
        List<CappedVendorSpendSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
