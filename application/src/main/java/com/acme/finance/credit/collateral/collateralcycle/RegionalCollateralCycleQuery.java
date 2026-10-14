package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional collateral cycles. Empty fields match all. */
public record RegionalCollateralCycleQuery(String label, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(RegionalCollateralCycle item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<RegionalCollateralCycle> apply(List<RegionalCollateralCycle> items) {
        List<RegionalCollateralCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
