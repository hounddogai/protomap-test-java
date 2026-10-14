package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional tax return adjustments. Empty fields match all. */
public record RegionalTaxReturnAdjustmentQuery(String unit, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(RegionalTaxReturnAdjustment item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalTaxReturnAdjustment> apply(List<RegionalTaxReturnAdjustment> items) {
        List<RegionalTaxReturnAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
