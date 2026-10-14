package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled variance thresholds. Empty fields match all. */
public record ScheduledVarianceThresholdQuery(String label, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(ScheduledVarianceThreshold item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledVarianceThreshold> apply(List<ScheduledVarianceThreshold> items) {
        List<ScheduledVarianceThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
