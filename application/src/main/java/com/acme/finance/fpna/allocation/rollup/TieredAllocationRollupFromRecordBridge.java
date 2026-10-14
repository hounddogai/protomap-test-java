package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.fpna.variance.baseline.ManualVarianceBudgetPolicies;
import com.acme.finance.fpna.variance.baseline.RollingVarianceRecord;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredAllocationRollupFromRecordBridge {
    private TieredAllocationRollupFromRecordBridge() {}

    public static Map<String, Double> summarizeRollingVarianceRecordsForRollup(List<RollingVarianceRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingVarianceRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TieredAllocationRollup> deriveTieredAllocationRollupsFromRecord(List<RollingVarianceRecord> items) {
        List<TieredAllocationRollup> out = new ArrayList<>();
        for (RollingVarianceRecord item : items) {
            TieredAllocationRollup derived = TieredAllocationRollups.newTieredAllocationRollup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeTieredAllocationRollup(TieredAllocationRollup item) {
        return ManualVarianceBudgetPolicies.classifyManualVarianceBudget(item.netLoad());
    }
}
