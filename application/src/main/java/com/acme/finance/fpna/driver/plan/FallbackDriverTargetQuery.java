package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback driver targets. Empty fields match all. */
public record FallbackDriverTargetQuery(String name, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(FallbackDriverTarget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<FallbackDriverTarget> apply(List<FallbackDriverTarget> items) {
        List<FallbackDriverTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
