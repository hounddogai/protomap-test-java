package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy billing snapshots. Empty fields match all. */
public record LegacyBillingSnapshotQuery(String source, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(LegacyBillingSnapshot item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyBillingSnapshot> apply(List<LegacyBillingSnapshot> items) {
        List<LegacyBillingSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
