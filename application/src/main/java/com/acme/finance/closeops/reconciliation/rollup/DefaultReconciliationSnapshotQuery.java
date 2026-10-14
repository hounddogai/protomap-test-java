package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default reconciliation snapshots. Empty fields match all. */
public record DefaultReconciliationSnapshotQuery(
        String channel,
        double minThreshold,
        List<String> statuses,
        int limit) {
    public boolean matches(DefaultReconciliationSnapshot item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultReconciliationSnapshot> apply(List<DefaultReconciliationSnapshot> items) {
        List<DefaultReconciliationSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
