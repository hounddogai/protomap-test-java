package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default tax return requests. Empty fields match all. */
public record DefaultTaxReturnRequestQuery(String unit, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(DefaultTaxReturnRequest item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultTaxReturnRequest> apply(List<DefaultTaxReturnRequest> items) {
        List<DefaultTaxReturnRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
