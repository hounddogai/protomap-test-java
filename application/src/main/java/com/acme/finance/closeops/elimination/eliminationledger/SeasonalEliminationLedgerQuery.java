package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal elimination ledgers. Empty fields match all. */
public record SeasonalEliminationLedgerQuery(String name, double minRate, List<String> statuses, int limit) {
    public boolean matches(SeasonalEliminationLedger item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<SeasonalEliminationLedger> apply(List<SeasonalEliminationLedger> items) {
        List<SeasonalEliminationLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
