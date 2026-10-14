package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.taxops.provision.window.FallbackProvisionForecast;
import com.acme.finance.taxops.provision.window.LenientProvisionWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusReviewFromForecastBridge {
    private NexusReviewFromForecastBridge() {}

    public static Map<String, Double> summarizeFallbackProvisionForecastsForReview(List<FallbackProvisionForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackProvisionForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<NexusReview> deriveNexusReviewsFromForecast(List<FallbackProvisionForecast> items) {
        List<NexusReview> out = new ArrayList<>();
        for (FallbackProvisionForecast item : items) {
            NexusReview derived = NexusReviews.newNexusReview(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceNexusReview(NexusReview item) {
        return LenientProvisionWindowPolicies.lenientProvisionWindowBucket(item.effectiveVolume());
    }
}
