package com.acme.finance.leasing.renewal.review;

import com.acme.finance.leasing.remeasurement.agreement.RemeasurementAgreement;
import com.acme.finance.leasing.remeasurement.agreement.RemeasurementAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveRenewalProfileFromAgreementBridge {
    private AdaptiveRenewalProfileFromAgreementBridge() {}

    public static Map<String, Double> summarizeRemeasurementAgreementsForProfile(List<RemeasurementAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveRenewalProfile> deriveAdaptiveRenewalProfilesFromAgreement(List<RemeasurementAgreement> items) {
        List<AdaptiveRenewalProfile> out = new ArrayList<>();
        for (RemeasurementAgreement item : items) {
            AdaptiveRenewalProfile derived = AdaptiveRenewalProfiles.newAdaptiveRenewalProfile(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyAdaptiveRenewalProfile(AdaptiveRenewalProfile item) {
        return RemeasurementAgreementPolicies.remeasurementAgreementBucket(item.projectedLoad());
    }
}
