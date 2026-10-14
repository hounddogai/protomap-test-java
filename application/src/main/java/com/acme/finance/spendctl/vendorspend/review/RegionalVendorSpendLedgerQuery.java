package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional vendor spend ledgers. Empty fields match all. */
public record RegionalVendorSpendLedgerQuery(String name, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(RegionalVendorSpendLedger item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalVendorSpendLedger> apply(List<RegionalVendorSpendLedger> items) {
        List<RegionalVendorSpendLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
