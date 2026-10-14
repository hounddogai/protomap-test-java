package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal liquidity metrics. Empty fields match all. */
public record SeasonalLiquidityMetricQuery(String category, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(SeasonalLiquidityMetric item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalLiquidityMetric> apply(List<SeasonalLiquidityMetric> items) {
        List<SeasonalLiquidityMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
