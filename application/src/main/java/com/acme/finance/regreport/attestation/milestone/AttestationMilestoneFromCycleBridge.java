package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.regreport.statutoryreturn.template.StatutoryReturnCycle;
import com.acme.finance.regreport.statutoryreturn.template.StatutoryReturnTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationMilestoneFromCycleBridge {
    private AttestationMilestoneFromCycleBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnCyclesForMilestone(List<StatutoryReturnCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationMilestone> deriveAttestationMilestonesFromCycle(List<StatutoryReturnCycle> items) {
        List<AttestationMilestone> out = new ArrayList<>();
        for (StatutoryReturnCycle item : items) {
            AttestationMilestone derived = AttestationMilestones.newAttestationMilestone(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveAttestationMilestone(AttestationMilestone item) {
        return StatutoryReturnTemplatePolicies.statutoryReturnTemplateBucket(item.projectedTotal());
    }
}
