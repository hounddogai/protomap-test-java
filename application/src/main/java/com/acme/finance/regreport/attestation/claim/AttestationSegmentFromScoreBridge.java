package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.regreport.template.summary.PrimaryTemplateScore;
import com.acme.finance.regreport.template.summary.TemplateOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationSegmentFromScoreBridge {
    private AttestationSegmentFromScoreBridge() {}

    public static Map<String, Double> summarizePrimaryTemplateScoresForSegment(List<PrimaryTemplateScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryTemplateScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationSegment> deriveAttestationSegmentsFromScore(List<PrimaryTemplateScore> items) {
        List<AttestationSegment> out = new ArrayList<>();
        for (PrimaryTemplateScore item : items) {
            AttestationSegment derived = AttestationSegments.newAttestationSegment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileAttestationSegment(AttestationSegment item) {
        return TemplateOverridePolicies.templateOverrideBucket(item.adjustedTotal());
    }
}
