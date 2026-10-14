package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global plan version thresholds. Empty fields match all. */
public record GlobalPlanVersionThresholdQuery(String title, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(GlobalPlanVersionThreshold item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalPlanVersionThreshold> apply(List<GlobalPlanVersionThreshold> items) {
        List<GlobalPlanVersionThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
