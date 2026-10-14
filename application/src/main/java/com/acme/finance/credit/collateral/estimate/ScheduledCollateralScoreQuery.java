package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled collateral scores. Empty fields match all. */
public record ScheduledCollateralScoreQuery(String unit, double minWeight, List<String> statuses, int limit) {
    public boolean matches(ScheduledCollateralScore item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledCollateralScore> apply(List<ScheduledCollateralScore> items) {
        List<ScheduledCollateralScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
