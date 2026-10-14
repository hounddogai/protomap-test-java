package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient plan version adjustments. Empty fields match all. */
public record LenientPlanVersionAdjustmentQuery(String name, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(LenientPlanVersionAdjustment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<LenientPlanVersionAdjustment> apply(List<LenientPlanVersionAdjustment> items) {
        List<LenientPlanVersionAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
