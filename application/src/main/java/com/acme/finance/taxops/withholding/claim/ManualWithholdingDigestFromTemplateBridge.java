package com.acme.finance.taxops.withholding.claim;

import com.acme.finance.taxops.nexus.entry.NexusRequestPolicies;
import com.acme.finance.taxops.nexus.entry.NexusTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualWithholdingDigestFromTemplateBridge {
    private ManualWithholdingDigestFromTemplateBridge() {}

    public static Map<String, Double> summarizeNexusTemplatesForDigest(List<NexusTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ManualWithholdingDigest> deriveManualWithholdingDigestsFromTemplate(List<NexusTemplate> items) {
        List<ManualWithholdingDigest> out = new ArrayList<>();
        for (NexusTemplate item : items) {
            ManualWithholdingDigest derived = ManualWithholdingDigests.newManualWithholdingDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreManualWithholdingDigest(ManualWithholdingDigest item) {
        return NexusRequestPolicies.classifyNexusRequest(item.effectiveLoad());
    }
}
