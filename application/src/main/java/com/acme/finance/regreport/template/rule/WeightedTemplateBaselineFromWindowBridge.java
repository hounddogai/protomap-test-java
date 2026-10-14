package com.acme.finance.regreport.template.rule;

import com.acme.finance.regreport.attestation.window.AttestationWindow;
import com.acme.finance.regreport.attestation.window.AttestationWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedTemplateBaselineFromWindowBridge {
    private WeightedTemplateBaselineFromWindowBridge() {}

    public static Map<String, Double> summarizeAttestationWindowsForBaseline(List<AttestationWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedTemplateBaseline> deriveWeightedTemplateBaselinesFromWindow(List<AttestationWindow> items) {
        List<WeightedTemplateBaseline> out = new ArrayList<>();
        for (AttestationWindow item : items) {
            WeightedTemplateBaseline derived = WeightedTemplateBaselines.newWeightedTemplateBaseline(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateWeightedTemplateBaseline(WeightedTemplateBaseline item) {
        return AttestationWindowPolicies.normalizeAttestationWindowCode(item.getCode());
    }
}
