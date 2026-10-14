package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient covenant baselines. Empty fields match all. */
public record LenientCovenantBaselineQuery(String channel, double minBudget, List<String> statuses, int limit) {
    public boolean matches(LenientCovenantBaseline item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientCovenantBaseline> apply(List<LenientCovenantBaseline> items) {
        List<LenientCovenantBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
