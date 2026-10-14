package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.taxops.nexus.target.NexusRollupPolicies;
import com.acme.finance.taxops.nexus.target.NexusTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingSnapshotFromTargetBridge {
    private WithholdingSnapshotFromTargetBridge() {}

    public static Map<String, Double> summarizeNexusTargetsForSnapshot(List<NexusTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingSnapshot> deriveWithholdingSnapshotsFromTarget(List<NexusTarget> items) {
        List<WithholdingSnapshot> out = new ArrayList<>();
        for (NexusTarget item : items) {
            WithholdingSnapshot derived = WithholdingSnapshots.newWithholdingSnapshot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankWithholdingSnapshot(WithholdingSnapshot item) {
        return NexusRollupPolicies.normalizeNexusRollupCode(item.getCode());
    }
}
