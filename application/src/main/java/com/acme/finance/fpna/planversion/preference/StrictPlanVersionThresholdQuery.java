package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict plan version thresholds. Empty fields match all. */
public record StrictPlanVersionThresholdQuery(String region, int minRevision, List<String> statuses, int limit) {
    public boolean matches(StrictPlanVersionThreshold item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictPlanVersionThreshold> apply(List<StrictPlanVersionThreshold> items) {
        List<StrictPlanVersionThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
