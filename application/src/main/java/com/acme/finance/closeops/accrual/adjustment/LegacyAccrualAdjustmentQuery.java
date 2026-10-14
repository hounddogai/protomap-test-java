package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy accrual adjustments. Empty fields match all. */
public record LegacyAccrualAdjustmentQuery(String country, double minExposure, List<String> statuses, int limit) {
    public boolean matches(LegacyAccrualAdjustment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyAccrualAdjustment> apply(List<LegacyAccrualAdjustment> items) {
        List<LegacyAccrualAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
