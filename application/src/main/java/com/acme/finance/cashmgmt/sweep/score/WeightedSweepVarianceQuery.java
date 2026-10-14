package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted sweep variances. Empty fields match all. */
public record WeightedSweepVarianceQuery(String category, double minCost, List<String> statuses, int limit) {
    public boolean matches(WeightedSweepVariance item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedSweepVariance> apply(List<WeightedSweepVariance> items) {
        List<WeightedSweepVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
