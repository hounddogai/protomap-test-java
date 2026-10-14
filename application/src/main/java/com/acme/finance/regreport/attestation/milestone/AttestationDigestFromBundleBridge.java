package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.regreport.validation.quota.ValidationBundle;
import com.acme.finance.regreport.validation.quota.ValidationQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationDigestFromBundleBridge {
    private AttestationDigestFromBundleBridge() {}

    public static Map<String, Double> summarizeValidationBundlesForDigest(List<ValidationBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationDigest> deriveAttestationDigestsFromBundle(List<ValidationBundle> items) {
        List<AttestationDigest> out = new ArrayList<>();
        for (ValidationBundle item : items) {
            AttestationDigest derived = AttestationDigests.newAttestationDigest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeAttestationDigest(AttestationDigest item) {
        return ValidationQuotaPolicies.normalizeValidationQuotaCode(item.getCode());
    }
}
