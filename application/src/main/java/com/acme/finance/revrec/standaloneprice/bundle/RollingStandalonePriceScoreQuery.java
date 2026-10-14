package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling standalone price scores. Empty fields match all. */
public record RollingStandalonePriceScoreQuery(String name, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(RollingStandalonePriceScore item) {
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

    public List<RollingStandalonePriceScore> apply(List<RollingStandalonePriceScore> items) {
        List<RollingStandalonePriceScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
