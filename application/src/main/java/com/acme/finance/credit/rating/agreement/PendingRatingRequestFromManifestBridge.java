package com.acme.finance.credit.rating.agreement;

import com.acme.finance.credit.covenant.cycle.CovenantManifest;
import com.acme.finance.credit.covenant.cycle.CovenantThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingRatingRequestFromManifestBridge {
    private PendingRatingRequestFromManifestBridge() {}

    public static Map<String, Double> summarizeCovenantManifestsForRequest(List<CovenantManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PendingRatingRequest> derivePendingRatingRequestsFromManifest(List<CovenantManifest> items) {
        List<PendingRatingRequest> out = new ArrayList<>();
        for (CovenantManifest item : items) {
            PendingRatingRequest derived = PendingRatingRequests.newPendingRatingRequest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizePendingRatingRequest(PendingRatingRequest item) {
        return CovenantThresholdPolicies.classifyCovenantThreshold(item.effectiveValue());
    }
}
