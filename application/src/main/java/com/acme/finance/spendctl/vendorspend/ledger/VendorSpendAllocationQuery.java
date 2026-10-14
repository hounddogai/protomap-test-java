package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects vendor spend allocations. Empty fields match all. */
public record VendorSpendAllocationQuery(String segment, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(VendorSpendAllocation item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<VendorSpendAllocation> apply(List<VendorSpendAllocation> items) {
        List<VendorSpendAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
