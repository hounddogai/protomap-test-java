package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.fpna.variance.variancebundle.PendingVarianceCycle;
import com.acme.finance.fpna.variance.variancebundle.PendingVarianceCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceClaimFromCycleBridge {
    private VarianceClaimFromCycleBridge() {}

    public static Map<String, Double> summarizePendingVarianceCyclesForClaim(List<PendingVarianceCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingVarianceCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceClaim> deriveVarianceClaimsFromCycle(List<PendingVarianceCycle> items) {
        List<VarianceClaim> out = new ArrayList<>();
        for (PendingVarianceCycle item : items) {
            VarianceClaim derived = VarianceClaims.newVarianceClaim(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignVarianceClaim(VarianceClaim item) {
        return PendingVarianceCyclePolicies.pendingVarianceCycleBucket(item.measuredValue());
    }
}
