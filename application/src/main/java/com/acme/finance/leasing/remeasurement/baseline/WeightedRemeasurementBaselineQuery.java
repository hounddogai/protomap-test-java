package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted remeasurement baselines. Empty fields match all. */
public record WeightedRemeasurementBaselineQuery(String category, int minPriority, List<String> statuses, int limit) {
    public boolean matches(WeightedRemeasurementBaseline item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedRemeasurementBaseline> apply(List<WeightedRemeasurementBaseline> items) {
        List<WeightedRemeasurementBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
