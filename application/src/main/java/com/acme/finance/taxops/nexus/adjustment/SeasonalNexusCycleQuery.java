package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal nexus cycles. Empty fields match all. */
public record SeasonalNexusCycleQuery(String source, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(SeasonalNexusCycle item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalNexusCycle> apply(List<SeasonalNexusCycle> items) {
        List<SeasonalNexusCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
