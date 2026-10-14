package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched exposure bundles. Empty fields match all. */
public record BatchedExposureBundleQuery(String name, double minScore, List<String> statuses, int limit) {
    public boolean matches(BatchedExposureBundle item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedExposureBundle> apply(List<BatchedExposureBundle> items) {
        List<BatchedExposureBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
