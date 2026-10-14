package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.investor.capitalcall.policy.CapitalCallPolicyPolicies;
import com.acme.finance.investor.capitalcall.policy.StrictCapitalCallOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictFundSnapshotFromOverrideBridge {
    private StrictFundSnapshotFromOverrideBridge() {}

    public static Map<String, Double> summarizeStrictCapitalCallOverridesForSnapshot(List<StrictCapitalCallOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictCapitalCallOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictFundSnapshot> deriveStrictFundSnapshotsFromOverride(List<StrictCapitalCallOverride> items) {
        List<StrictFundSnapshot> out = new ArrayList<>();
        for (StrictCapitalCallOverride item : items) {
            StrictFundSnapshot derived = StrictFundSnapshots.newStrictFundSnapshot(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleStrictFundSnapshot(StrictFundSnapshot item) {
        return CapitalCallPolicyPolicies.classifyCapitalCallPolicy(item.netTotal());
    }
}
