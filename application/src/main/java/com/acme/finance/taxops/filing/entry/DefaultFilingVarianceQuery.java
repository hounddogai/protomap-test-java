package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default filing variances. Empty fields match all. */
public record DefaultFilingVarianceQuery(String country, double minRate, List<String> statuses, int limit) {
    public boolean matches(DefaultFilingVariance item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultFilingVariance> apply(List<DefaultFilingVariance> items) {
        List<DefaultFilingVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
