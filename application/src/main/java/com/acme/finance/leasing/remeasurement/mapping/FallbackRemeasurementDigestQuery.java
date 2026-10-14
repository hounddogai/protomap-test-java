package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback remeasurement digests. Empty fields match all. */
public record FallbackRemeasurementDigestQuery(String source, int minPriority, List<String> statuses, int limit) {
    public boolean matches(FallbackRemeasurementDigest item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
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

    public List<FallbackRemeasurementDigest> apply(List<FallbackRemeasurementDigest> items) {
        List<FallbackRemeasurementDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
