package com.acme.finance.regreport.template.profile;

import com.acme.finance.regreport.attestation.attestationclaim.DefaultAttestationClaimPolicies;
import com.acme.finance.regreport.attestation.attestationclaim.ManualAttestationSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateRollupFromSegmentBridge {
    private TemplateRollupFromSegmentBridge() {}

    public static Map<String, Double> summarizeManualAttestationSegmentsForRollup(List<ManualAttestationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualAttestationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateRollup> deriveTemplateRollupsFromSegment(List<ManualAttestationSegment> items) {
        List<TemplateRollup> out = new ArrayList<>();
        for (ManualAttestationSegment item : items) {
            TemplateRollup derived = TemplateRollups.newTemplateRollup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateTemplateRollup(TemplateRollup item) {
        return DefaultAttestationClaimPolicies.classifyDefaultAttestationClaim(item.projectedExposure());
    }
}
