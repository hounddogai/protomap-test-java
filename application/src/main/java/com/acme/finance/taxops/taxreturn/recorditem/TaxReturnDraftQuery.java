package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax return drafts. Empty fields match all. */
public record TaxReturnDraftQuery(String unit, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(TaxReturnDraft item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxReturnDraft> apply(List<TaxReturnDraft> items) {
        List<TaxReturnDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
