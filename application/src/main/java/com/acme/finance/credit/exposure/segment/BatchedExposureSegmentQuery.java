package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched exposure segments. Empty fields match all. */
public record BatchedExposureSegmentQuery(String label, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(BatchedExposureSegment item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedExposureSegment> apply(List<BatchedExposureSegment> items) {
        List<BatchedExposureSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
