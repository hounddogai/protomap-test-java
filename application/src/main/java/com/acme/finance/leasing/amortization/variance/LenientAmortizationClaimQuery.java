package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient amortization claims. Empty fields match all. */
public record LenientAmortizationClaimQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(LenientAmortizationClaim item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientAmortizationClaim> apply(List<LenientAmortizationClaim> items) {
        List<LenientAmortizationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
