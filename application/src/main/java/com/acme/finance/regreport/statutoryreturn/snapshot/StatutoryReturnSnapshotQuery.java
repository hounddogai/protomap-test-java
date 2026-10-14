package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return snapshots. Empty fields match all. */
public record StatutoryReturnSnapshotQuery(String label, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnSnapshot item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnSnapshot> apply(List<StatutoryReturnSnapshot> items) {
        List<StatutoryReturnSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
