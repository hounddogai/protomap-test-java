package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary amortization cycles. Empty fields match all. */
public record PrimaryAmortizationCycleQuery(String title, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(PrimaryAmortizationCycle item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryAmortizationCycle> apply(List<PrimaryAmortizationCycle> items) {
        List<PrimaryAmortizationCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
