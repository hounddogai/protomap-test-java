package com.acme.finance.regreport.attestation.window;

import com.acme.finance.regreport.template.allocation.AdaptiveTemplateTierPolicies;
import com.acme.finance.regreport.template.allocation.DefaultTemplateEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationWindowFromEstimateBridge {
    private AttestationWindowFromEstimateBridge() {}

    public static Map<String, Double> summarizeDefaultTemplateEstimatesForWindow(List<DefaultTemplateEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultTemplateEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationWindow> deriveAttestationWindowsFromEstimate(List<DefaultTemplateEstimate> items) {
        List<AttestationWindow> out = new ArrayList<>();
        for (DefaultTemplateEstimate item : items) {
            AttestationWindow derived = AttestationWindows.newAttestationWindow(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankAttestationWindow(AttestationWindow item) {
        return AdaptiveTemplateTierPolicies.adaptiveTemplateTierWeight(5, true);
    }
}
