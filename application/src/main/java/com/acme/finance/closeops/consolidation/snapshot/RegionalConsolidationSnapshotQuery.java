package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional consolidation snapshots. Empty fields match all. */
public record RegionalConsolidationSnapshotQuery(String name, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(RegionalConsolidationSnapshot item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalConsolidationSnapshot> apply(List<RegionalConsolidationSnapshot> items) {
        List<RegionalConsolidationSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
