package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling elimination rollups. Empty fields match all. */
public record RollingEliminationRollupQuery(String country, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(RollingEliminationRollup item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingEliminationRollup> apply(List<RollingEliminationRollup> items) {
        List<RollingEliminationRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
