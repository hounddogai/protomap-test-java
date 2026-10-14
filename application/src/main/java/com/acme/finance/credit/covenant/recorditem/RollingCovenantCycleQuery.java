package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling covenant cycles. Empty fields match all. */
public record RollingCovenantCycleQuery(String region, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(RollingCovenantCycle item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<RollingCovenantCycle> apply(List<RollingCovenantCycle> items) {
        List<RollingCovenantCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
