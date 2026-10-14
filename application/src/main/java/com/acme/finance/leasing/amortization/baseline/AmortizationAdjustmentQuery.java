package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects amortization adjustments. Empty fields match all. */
public record AmortizationAdjustmentQuery(String category, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(AmortizationAdjustment item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AmortizationAdjustment> apply(List<AmortizationAdjustment> items) {
        List<AmortizationAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
