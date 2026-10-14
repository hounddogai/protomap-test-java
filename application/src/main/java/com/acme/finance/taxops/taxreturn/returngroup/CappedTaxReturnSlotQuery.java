package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped tax return slots. Empty fields match all. */
public record CappedTaxReturnSlotQuery(String name, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(CappedTaxReturnSlot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<CappedTaxReturnSlot> apply(List<CappedTaxReturnSlot> items) {
        List<CappedTaxReturnSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
