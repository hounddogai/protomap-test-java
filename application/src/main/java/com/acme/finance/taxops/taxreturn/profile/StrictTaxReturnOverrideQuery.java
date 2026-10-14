package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict tax return overrides. Empty fields match all. */
public record StrictTaxReturnOverrideQuery(String category, double minRate, List<String> statuses, int limit) {
    public boolean matches(StrictTaxReturnOverride item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<StrictTaxReturnOverride> apply(List<StrictTaxReturnOverride> items) {
        List<StrictTaxReturnOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
