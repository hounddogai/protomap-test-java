package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual amortization digests. Empty fields match all. */
public record ManualAmortizationDigestQuery(String category, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(ManualAmortizationDigest item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualAmortizationDigest> apply(List<ManualAmortizationDigest> items) {
        List<ManualAmortizationDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
