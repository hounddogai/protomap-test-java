package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.revrec.deferral.request.DeferralBundlePolicies;
import com.acme.finance.revrec.deferral.request.DeferralRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationCheckpointFromRequestBridge {
    private PerformanceObligationCheckpointFromRequestBridge() {}

    public static Map<String, Double> summarizeDeferralRequestsForCheckpoint(List<DeferralRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationCheckpoint> derivePerformanceObligationCheckpointsFromRequest(List<DeferralRequest> items) {
        List<PerformanceObligationCheckpoint> out = new ArrayList<>();
        for (DeferralRequest item : items) {
            PerformanceObligationCheckpoint derived = PerformanceObligationCheckpoints.newPerformanceObligationCheckpoint(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolvePerformanceObligationCheckpoint(PerformanceObligationCheckpoint item) {
        return DeferralBundlePolicies.classifyDeferralBundle(item.netTotal());
    }
}
