package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback collateral thresholds. Empty fields match all. */
public record FallbackCollateralThresholdQuery(String label, int minRetries, List<String> statuses, int limit) {
    public boolean matches(FallbackCollateralThreshold item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackCollateralThreshold> apply(List<FallbackCollateralThreshold> items) {
        List<FallbackCollateralThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
