package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict withholding adjustments. Empty fields match all. */
public record StrictWithholdingAdjustmentQuery(String label, double minScore, List<String> statuses, int limit) {
    public boolean matches(StrictWithholdingAdjustment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictWithholdingAdjustment> apply(List<StrictWithholdingAdjustment> items) {
        List<StrictWithholdingAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
