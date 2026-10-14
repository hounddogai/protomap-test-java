package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects collateral cycles. Empty fields match all. */
public record CollateralCycleQuery(String name, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(CollateralCycle item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CollateralCycle> apply(List<CollateralCycle> items) {
        List<CollateralCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
