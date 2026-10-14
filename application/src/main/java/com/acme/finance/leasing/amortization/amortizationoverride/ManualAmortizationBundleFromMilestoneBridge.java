package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.leasing.lease.baseline.GlobalLeaseMilestone;
import com.acme.finance.leasing.lease.baseline.GlobalLeaseMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualAmortizationBundleFromMilestoneBridge {
    private ManualAmortizationBundleFromMilestoneBridge() {}

    public static Map<String, Double> summarizeGlobalLeaseMilestonesForBundle(List<GlobalLeaseMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalLeaseMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ManualAmortizationBundle> deriveManualAmortizationBundlesFromMilestone(List<GlobalLeaseMilestone> items) {
        List<ManualAmortizationBundle> out = new ArrayList<>();
        for (GlobalLeaseMilestone item : items) {
            ManualAmortizationBundle derived = ManualAmortizationBundles.newManualAmortizationBundle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignManualAmortizationBundle(ManualAmortizationBundle item) {
        return GlobalLeaseMilestonePolicies.normalizeGlobalLeaseMilestoneCode(item.getCode());
    }
}
