package com.acme.finance.regreport.attestation.target;

import com.acme.finance.regreport.template.preference.TemplatePreference;
import com.acme.finance.regreport.template.preference.TemplatePreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalAttestationTargetFromPreferenceBridge {
    private GlobalAttestationTargetFromPreferenceBridge() {}

    public static Map<String, Double> summarizeTemplatePreferencesForTarget(List<TemplatePreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplatePreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalAttestationTarget> deriveGlobalAttestationTargetsFromPreference(List<TemplatePreference> items) {
        List<GlobalAttestationTarget> out = new ArrayList<>();
        for (TemplatePreference item : items) {
            GlobalAttestationTarget derived = GlobalAttestationTargets.newGlobalAttestationTarget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateGlobalAttestationTarget(GlobalAttestationTarget item) {
        return TemplatePreferencePolicies.classifyTemplatePreference(item.effectiveTotal());
    }
}
