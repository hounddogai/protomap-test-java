package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects elimination ledgers. Empty fields match all. */
public record EliminationLedgerQuery(String title, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(EliminationLedger item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<EliminationLedger> apply(List<EliminationLedger> items) {
        List<EliminationLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
