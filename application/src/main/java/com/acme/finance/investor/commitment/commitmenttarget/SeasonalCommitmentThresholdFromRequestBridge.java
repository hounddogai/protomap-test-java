package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.investor.capitalcall.policy.CapitalCallBundlePolicies;
import com.acme.finance.investor.capitalcall.policy.CapitalCallRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalCommitmentThresholdFromRequestBridge {
    private SeasonalCommitmentThresholdFromRequestBridge() {}

    public static Map<String, Double> summarizeCapitalCallRequestsForThreshold(List<CapitalCallRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalCommitmentThreshold> deriveSeasonalCommitmentThresholdsFromRequest(List<CapitalCallRequest> items) {
        List<SeasonalCommitmentThreshold> out = new ArrayList<>();
        for (CapitalCallRequest item : items) {
            SeasonalCommitmentThreshold derived = SeasonalCommitmentThresholds.newSeasonalCommitmentThreshold(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectSeasonalCommitmentThreshold(SeasonalCommitmentThreshold item) {
        return CapitalCallBundlePolicies.classifyCapitalCallBundle(item.netValue());
    }
}
