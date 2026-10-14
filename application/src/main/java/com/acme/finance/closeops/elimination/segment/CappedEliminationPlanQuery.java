package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped elimination plans. Empty fields match all. */
public record CappedEliminationPlanQuery(String channel, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(CappedEliminationPlan item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedEliminationPlan> apply(List<CappedEliminationPlan> items) {
        List<CappedEliminationPlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
