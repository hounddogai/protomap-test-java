package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped plan version variances. Empty fields match all. */
public record CappedPlanVersionVarianceQuery(String region, double minRatio, List<String> statuses, int limit) {
    public boolean matches(CappedPlanVersionVariance item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedPlanVersionVariance> apply(List<CappedPlanVersionVariance> items) {
        List<CappedPlanVersionVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
