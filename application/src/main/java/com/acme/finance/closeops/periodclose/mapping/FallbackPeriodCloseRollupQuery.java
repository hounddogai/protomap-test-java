package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback period close rollups. Empty fields match all. */
public record FallbackPeriodCloseRollupQuery(String source, double minRate, List<String> statuses, int limit) {
    public boolean matches(FallbackPeriodCloseRollup item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackPeriodCloseRollup> apply(List<FallbackPeriodCloseRollup> items) {
        List<FallbackPeriodCloseRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
