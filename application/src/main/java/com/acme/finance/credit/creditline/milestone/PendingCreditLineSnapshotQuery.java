package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending credit line snapshots. Empty fields match all. */
public record PendingCreditLineSnapshotQuery(String name, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(PendingCreditLineSnapshot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<PendingCreditLineSnapshot> apply(List<PendingCreditLineSnapshot> items) {
        List<PendingCreditLineSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
