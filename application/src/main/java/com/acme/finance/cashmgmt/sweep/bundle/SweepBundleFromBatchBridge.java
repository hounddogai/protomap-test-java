package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.cashmgmt.sweep.sweepcycle.TieredSweepBatch;
import com.acme.finance.cashmgmt.sweep.sweepcycle.TieredSweepBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepBundleFromBatchBridge {
    private SweepBundleFromBatchBridge() {}

    public static Map<String, Double> summarizeTieredSweepBatchesForBundle(List<TieredSweepBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredSweepBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SweepBundle> deriveSweepBundlesFromBatch(List<TieredSweepBatch> items) {
        List<SweepBundle> out = new ArrayList<>();
        for (TieredSweepBatch item : items) {
            SweepBundle derived = SweepBundles.newSweepBundle(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifySweepBundle(SweepBundle item) {
        return TieredSweepBatchPolicies.normalizeTieredSweepBatchCode(item.getCode());
    }
}
