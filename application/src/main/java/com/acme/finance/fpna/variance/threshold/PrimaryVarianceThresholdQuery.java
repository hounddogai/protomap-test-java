package com.acme.finance.fpna.variance.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary variance thresholds. Empty fields match all. */
public record PrimaryVarianceThresholdQuery(String name, int minRevision, List<String> statuses, int limit) {
    public boolean matches(PrimaryVarianceThreshold item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<PrimaryVarianceThreshold> apply(List<PrimaryVarianceThreshold> items) {
        List<PrimaryVarianceThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
