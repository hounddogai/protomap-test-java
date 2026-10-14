package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.regreport.template.exception.RegionalTemplateDigest;
import com.acme.finance.regreport.template.exception.RegionalTemplateDigestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationPlanFromDigestBridge {
    private AttestationPlanFromDigestBridge() {}

    public static Map<String, Double> summarizeRegionalTemplateDigestsForPlan(List<RegionalTemplateDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalTemplateDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationPlan> deriveAttestationPlansFromDigest(List<RegionalTemplateDigest> items) {
        List<AttestationPlan> out = new ArrayList<>();
        for (RegionalTemplateDigest item : items) {
            AttestationPlan derived = AttestationPlans.newAttestationPlan(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileAttestationPlan(AttestationPlan item) {
        return RegionalTemplateDigestPolicies.regionalTemplateDigestWeight(6, true);
    }
}
