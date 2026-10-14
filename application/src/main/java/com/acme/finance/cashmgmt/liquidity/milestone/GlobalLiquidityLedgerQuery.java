package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global liquidity ledgers. Empty fields match all. */
public record GlobalLiquidityLedgerQuery(String label, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(GlobalLiquidityLedger item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalLiquidityLedger> apply(List<GlobalLiquidityLedger> items) {
        List<GlobalLiquidityLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
