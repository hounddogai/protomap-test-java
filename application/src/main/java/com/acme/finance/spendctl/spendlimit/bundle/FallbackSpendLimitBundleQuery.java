package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback spend limit bundles. Empty fields match all. */
public record FallbackSpendLimitBundleQuery(String label, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(FallbackSpendLimitBundle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackSpendLimitBundle> apply(List<FallbackSpendLimitBundle> items) {
        List<FallbackSpendLimitBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
