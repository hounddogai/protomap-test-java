package com.acme.finance.regreport.attestation.window;

import com.acme.finance.regreport.statutoryreturn.score.LegacyStatutoryReturnScore;
import com.acme.finance.regreport.statutoryreturn.score.PrimaryStatutoryReturnVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationWindowFromScoreBridge {
    private AttestationWindowFromScoreBridge() {}

    public static Map<String, Double> summarizeLegacyStatutoryReturnScoresForWindow(List<LegacyStatutoryReturnScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyStatutoryReturnScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationWindow> deriveAttestationWindowsFromScore(List<LegacyStatutoryReturnScore> items) {
        List<AttestationWindow> out = new ArrayList<>();
        for (LegacyStatutoryReturnScore item : items) {
            AttestationWindow derived = AttestationWindows.newAttestationWindow(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleAttestationWindow(AttestationWindow item) {
        return PrimaryStatutoryReturnVariancePolicies.classifyPrimaryStatutoryReturnVariance(item.adjustedValue());
    }
}
