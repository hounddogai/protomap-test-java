package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capital call ledgers. Empty fields match all. */
public record CapitalCallLedgerQuery(String country, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(CapitalCallLedger item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<CapitalCallLedger> apply(List<CapitalCallLedger> items) {
        List<CapitalCallLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
