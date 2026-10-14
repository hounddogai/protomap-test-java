package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tax return snapshots. Empty fields match all. */
public record TaxReturnSnapshotQuery(String locale, double minRatio, List<String> statuses, int limit) {
    public boolean matches(TaxReturnSnapshot item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TaxReturnSnapshot> apply(List<TaxReturnSnapshot> items) {
        List<TaxReturnSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
