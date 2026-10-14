package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted amortization overrides. Empty fields match all. */
public record WeightedAmortizationOverrideQuery(
        String label,
        double minInterestRate,
        List<String> statuses,
        int limit) {
    public boolean matches(WeightedAmortizationOverride item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<WeightedAmortizationOverride> apply(List<WeightedAmortizationOverride> items) {
        List<WeightedAmortizationOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
