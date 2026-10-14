package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.regreport.attestation.threshold.AttestationPlan;
import com.acme.finance.regreport.attestation.threshold.AttestationPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalValidationDigestFromPlanBridge {
    private SeasonalValidationDigestFromPlanBridge() {}

    public static Map<String, Double> summarizeAttestationPlansForDigest(List<AttestationPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalValidationDigest> deriveSeasonalValidationDigestsFromPlan(List<AttestationPlan> items) {
        List<SeasonalValidationDigest> out = new ArrayList<>();
        for (AttestationPlan item : items) {
            SeasonalValidationDigest derived = SeasonalValidationDigests.newSeasonalValidationDigest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitSeasonalValidationDigest(SeasonalValidationDigest item) {
        return AttestationPlanPolicies.attestationPlanBucket(item.weightedVolume());
    }
}
