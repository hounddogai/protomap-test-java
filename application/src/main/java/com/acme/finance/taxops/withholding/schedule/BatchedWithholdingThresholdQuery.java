package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched withholding thresholds. Empty fields match all. */
public record BatchedWithholdingThresholdQuery(String category, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(BatchedWithholdingThreshold item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedWithholdingThreshold> apply(List<BatchedWithholdingThreshold> items) {
        List<BatchedWithholdingThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
