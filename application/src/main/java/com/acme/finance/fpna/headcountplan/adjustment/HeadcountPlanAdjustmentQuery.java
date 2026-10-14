package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan adjustments. Empty fields match all. */
public record HeadcountPlanAdjustmentQuery(String title, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanAdjustment item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<HeadcountPlanAdjustment> apply(List<HeadcountPlanAdjustment> items) {
        List<HeadcountPlanAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
