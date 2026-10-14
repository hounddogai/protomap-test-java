package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects remeasurement snapshots. Empty fields match all. */
public record RemeasurementSnapshotQuery(String region, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(RemeasurementSnapshot item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RemeasurementSnapshot> apply(List<RemeasurementSnapshot> items) {
        List<RemeasurementSnapshot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
