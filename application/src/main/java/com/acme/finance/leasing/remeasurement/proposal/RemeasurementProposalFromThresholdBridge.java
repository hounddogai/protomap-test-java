package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.leasing.lease.threshold.LeaseScorePolicies;
import com.acme.finance.leasing.lease.threshold.LeaseThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RemeasurementProposalFromThresholdBridge {
    private RemeasurementProposalFromThresholdBridge() {}

    public static Map<String, Double> summarizeLeaseThresholdsForProposal(List<LeaseThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RemeasurementProposal> deriveRemeasurementProposalsFromThreshold(List<LeaseThreshold> items) {
        List<RemeasurementProposal> out = new ArrayList<>();
        for (LeaseThreshold item : items) {
            RemeasurementProposal derived = RemeasurementProposals.newRemeasurementProposal(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchRemeasurementProposal(RemeasurementProposal item) {
        return LeaseScorePolicies.classifyLeaseScore(item.netValue());
    }
}
