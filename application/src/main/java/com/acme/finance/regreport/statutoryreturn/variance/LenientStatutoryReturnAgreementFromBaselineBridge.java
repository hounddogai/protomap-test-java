package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.regreport.attestation.baseline.AttestationGroupPolicies;
import com.acme.finance.regreport.attestation.baseline.StrictAttestationBaseline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientStatutoryReturnAgreementFromBaselineBridge {
    private LenientStatutoryReturnAgreementFromBaselineBridge() {}

    public static Map<String, Double> summarizeStrictAttestationBaselinesForAgreement(List<StrictAttestationBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAttestationBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientStatutoryReturnAgreement> deriveLenientStatutoryReturnAgreementsFromBaseline(List<StrictAttestationBaseline> items) {
        List<LenientStatutoryReturnAgreement> out = new ArrayList<>();
        for (StrictAttestationBaseline item : items) {
            LenientStatutoryReturnAgreement derived = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double rankLenientStatutoryReturnAgreement(LenientStatutoryReturnAgreement item) {
        return AttestationGroupPolicies.attestationGroupWeight(8, true);
    }
}
