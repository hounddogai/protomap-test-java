package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy credit line snapshots. Empty fields match all. */
public record LegacyCreditLineSnapshotQuery(String unit, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(LegacyCreditLineSnapshot item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<LegacyCreditLineSnapshot> apply(List<LegacyCreditLineSnapshot> items) {
        List<LegacyCreditLineSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
