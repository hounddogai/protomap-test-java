package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional pool ledgers. Empty fields match all. */
public record RegionalPoolLedgerQuery(String category, double minBudget, List<String> statuses, int limit) {
    public boolean matches(RegionalPoolLedger item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<RegionalPoolLedger> apply(List<RegionalPoolLedger> items) {
        List<RegionalPoolLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
