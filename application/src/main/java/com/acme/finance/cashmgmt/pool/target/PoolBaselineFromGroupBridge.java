package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.cashmgmt.pool.allocation.PoolEntryPolicies;
import com.acme.finance.cashmgmt.pool.allocation.PoolGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolBaselineFromGroupBridge {
    private PoolBaselineFromGroupBridge() {}

    public static Map<String, Double> summarizePoolGroupsForBaseline(List<PoolGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PoolBaseline> derivePoolBaselinesFromGroup(List<PoolGroup> items) {
        List<PoolBaseline> out = new ArrayList<>();
        for (PoolGroup item : items) {
            PoolBaseline derived = PoolBaselines.newPoolBaseline(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scorePoolBaseline(PoolBaseline item) {
        return PoolEntryPolicies.normalizePoolEntryCode(item.getCode());
    }
}
