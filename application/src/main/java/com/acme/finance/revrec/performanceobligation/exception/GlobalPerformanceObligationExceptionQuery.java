package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global performance obligation exceptions. Empty fields match all. */
public record GlobalPerformanceObligationExceptionQuery(
        String channel,
        double minTaxRate,
        List<String> statuses,
        int limit) {
    public boolean matches(GlobalPerformanceObligationException item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<GlobalPerformanceObligationException> apply(List<GlobalPerformanceObligationException> items) {
        List<GlobalPerformanceObligationException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
