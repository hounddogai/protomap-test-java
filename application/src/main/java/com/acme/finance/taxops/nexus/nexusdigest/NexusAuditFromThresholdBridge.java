package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.taxops.filing.segment.DefaultFilingThreshold;
import com.acme.finance.taxops.filing.segment.FilingProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusAuditFromThresholdBridge {
    private NexusAuditFromThresholdBridge() {}

    public static Map<String, Double> summarizeDefaultFilingThresholdsForAudit(List<DefaultFilingThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultFilingThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<NexusAudit> deriveNexusAuditsFromThreshold(List<DefaultFilingThreshold> items) {
        List<NexusAudit> out = new ArrayList<>();
        for (DefaultFilingThreshold item : items) {
            NexusAudit derived = NexusAudits.newNexusAudit(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeNexusAudit(NexusAudit item) {
        return FilingProfilePolicies.classifyFilingProfile(item.effectiveTotal());
    }
}
