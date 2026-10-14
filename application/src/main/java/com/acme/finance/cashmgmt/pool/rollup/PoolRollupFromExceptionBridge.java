package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.cashmgmt.pool.mapping.PoolException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolRollupFromExceptionBridge {
    private PoolRollupFromExceptionBridge() {}

    public static Map<String, Double> summarizePoolExceptionsForRollup(List<PoolException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PoolRollup> derivePoolRollupsFromException(List<PoolException> items) {
        List<PoolRollup> out = new ArrayList<>();
        for (PoolException item : items) {
            PoolRollup derived = PoolRollups.newPoolRollup(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }
}
