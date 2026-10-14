package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.regreport.filing.estimate.PrimaryFilingExceptionPolicies;
import com.acme.finance.regreport.filing.estimate.SeasonalFilingEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationGroupFromEstimateBridge {
    private AttestationGroupFromEstimateBridge() {}

    public static Map<String, Double> summarizeSeasonalFilingEstimatesForGroup(List<SeasonalFilingEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalFilingEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationGroup> deriveAttestationGroupsFromEstimate(List<SeasonalFilingEstimate> items) {
        List<AttestationGroup> out = new ArrayList<>();
        for (SeasonalFilingEstimate item : items) {
            AttestationGroup derived = AttestationGroups.newAttestationGroup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAttestationGroup(AttestationGroup item) {
        return PrimaryFilingExceptionPolicies.primaryFilingExceptionBucket(item.effectiveVolume());
    }
}
