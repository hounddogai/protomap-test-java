package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict capital call mappings. Empty fields match all. */
public record StrictCapitalCallMappingQuery(String label, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(StrictCapitalCallMapping item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<StrictCapitalCallMapping> apply(List<StrictCapitalCallMapping> items) {
        List<StrictCapitalCallMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
