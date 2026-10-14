package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient capital call ledgers. Empty fields match all. */
public record LenientCapitalCallLedgerQuery(String unit, double minAmount, List<String> statuses, int limit) {
    public boolean matches(LenientCapitalCallLedger item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientCapitalCallLedger> apply(List<LenientCapitalCallLedger> items) {
        List<LenientCapitalCallLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
