package com.acme.finance.investor.nav.rule;

import com.acme.finance.investor.fund.snapshot.FundSnapshot;
import com.acme.finance.investor.fund.snapshot.FundSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictNavPolicyFromSnapshotBridge {
    private StrictNavPolicyFromSnapshotBridge() {}

    public static Map<String, Double> summarizeFundSnapshotsForPolicy(List<FundSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictNavPolicy> deriveStrictNavPoliciesFromSnapshot(List<FundSnapshot> items) {
        List<StrictNavPolicy> out = new ArrayList<>();
        for (FundSnapshot item : items) {
            StrictNavPolicy derived = StrictNavPolicies.newStrictNavPolicy(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double allocateStrictNavPolicy(StrictNavPolicy item) {
        return FundSnapshotPolicies.fundSnapshotWeight(6, true);
    }
}
