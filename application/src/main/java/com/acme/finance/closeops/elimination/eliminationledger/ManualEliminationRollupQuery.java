package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual elimination rollups. Empty fields match all. */
public record ManualEliminationRollupQuery(String country, double minCost, List<String> statuses, int limit) {
    public boolean matches(ManualEliminationRollup item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualEliminationRollup> apply(List<ManualEliminationRollup> items) {
        List<ManualEliminationRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
