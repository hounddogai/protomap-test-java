package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered plan version thresholds. Empty fields match all. */
public record TieredPlanVersionThresholdQuery(String title, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(TieredPlanVersionThreshold item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredPlanVersionThreshold> apply(List<TieredPlanVersionThreshold> items) {
        List<TieredPlanVersionThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
