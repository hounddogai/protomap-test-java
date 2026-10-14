package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient tax lot adjustments. Empty fields match all. */
public record LenientTaxLotAdjustmentQuery(String label, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(LenientTaxLotAdjustment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientTaxLotAdjustment> apply(List<LenientTaxLotAdjustment> items) {
        List<LenientTaxLotAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
