package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default amortization cycles. Empty fields match all. */
public record DefaultAmortizationCycleQuery(String region, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(DefaultAmortizationCycle item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultAmortizationCycle> apply(List<DefaultAmortizationCycle> items) {
        List<DefaultAmortizationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
