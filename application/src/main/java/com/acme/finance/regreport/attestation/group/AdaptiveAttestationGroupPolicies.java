package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveAttestationGroupPolicies {
    private AdaptiveAttestationGroupPolicies() {}

    public static String adaptiveAttestationGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a adaptive attestation group code in its canonical AAG- form. */
    public static String normalizeAdaptiveAttestationGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AAG-")) {
            return clean;
        }
        return String.format("AAG-%s", clean.replace(" ", "-"));
    }
}
