package com.acme.finance.regreport.template.allocation;

import com.acme.finance.regreport.attestation.attestationthreshold.AttestationAdjustmentPolicies;
import com.acme.finance.regreport.attestation.attestationthreshold.AttestationVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveTemplateTierFromVarianceBridge {
    private AdaptiveTemplateTierFromVarianceBridge() {}

    public static Map<String, Double> summarizeAttestationVariancesForTier(List<AttestationVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveTemplateTier> deriveAdaptiveTemplateTiersFromVariance(List<AttestationVariance> items) {
        List<AdaptiveTemplateTier> out = new ArrayList<>();
        for (AttestationVariance item : items) {
            AdaptiveTemplateTier derived = AdaptiveTemplateTiers.newAdaptiveTemplateTier(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planAdaptiveTemplateTier(AdaptiveTemplateTier item) {
        return AttestationAdjustmentPolicies.attestationAdjustmentBucket(item.adjustedVolume());
    }
}
