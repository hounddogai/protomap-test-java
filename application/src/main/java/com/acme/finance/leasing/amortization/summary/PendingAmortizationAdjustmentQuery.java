package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending amortization adjustments. Empty fields match all. */
public record PendingAmortizationAdjustmentQuery(String title, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(PendingAmortizationAdjustment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingAmortizationAdjustment> apply(List<PendingAmortizationAdjustment> items) {
        List<PendingAmortizationAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
