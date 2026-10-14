package com.acme.finance.regreport.attestation.preference;

import com.acme.finance.regreport.submission.adjustment.SubmissionBudgetPolicies;
import com.acme.finance.regreport.submission.adjustment.SubmissionOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationPreferenceFromOverrideBridge {
    private AttestationPreferenceFromOverrideBridge() {}

    public static Map<String, Double> summarizeSubmissionOverridesForPreference(List<SubmissionOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationPreference> deriveAttestationPreferencesFromOverride(List<SubmissionOverride> items) {
        List<AttestationPreference> out = new ArrayList<>();
        for (SubmissionOverride item : items) {
            AttestationPreference derived = AttestationPreferences.newAttestationPreference(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeAttestationPreference(AttestationPreference item) {
        return SubmissionBudgetPolicies.submissionBudgetBucket(item.projectedVolume());
    }
}
