package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.fpna.variance.bundle.VarianceQuotaPolicies;
import com.acme.finance.fpna.variance.bundle.VarianceTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceSlotFromTargetBridge {
    private VarianceSlotFromTargetBridge() {}

    public static Map<String, Double> summarizeVarianceTargetsForSlot(List<VarianceTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceSlot> deriveVarianceSlotsFromTarget(List<VarianceTarget> items) {
        List<VarianceSlot> out = new ArrayList<>();
        for (VarianceTarget item : items) {
            VarianceSlot derived = VarianceSlots.newVarianceSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeVarianceSlot(VarianceSlot item) {
        return VarianceQuotaPolicies.classifyVarianceQuota(item.netTotal());
    }
}
