package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary amortization overrides. Empty fields match all. */
public record PrimaryAmortizationOverrideQuery(String unit, int minRetries, List<String> statuses, int limit) {
    public boolean matches(PrimaryAmortizationOverride item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryAmortizationOverride> apply(List<PrimaryAmortizationOverride> items) {
        List<PrimaryAmortizationOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
