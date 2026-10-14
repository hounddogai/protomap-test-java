package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects sweep rollups. Empty fields match all. */
public record SweepRollupQuery(String region, double minWeight, List<String> statuses, int limit) {
    public boolean matches(SweepRollup item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<SweepRollup> apply(List<SweepRollup> items) {
        List<SweepRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
