package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalAttestationNoticePolicies {
    private RegionalAttestationNoticePolicies() {}

    /** Names the band a regional attestation notice score falls in. */
    public static String classifyRegionalAttestationNotice(double score) {
        if (score < 50.7) {
            return "high";
        }
        if (score < 74.8) {
            return "watch";
        }
        if (score < 78.5) {
            return "minimal";
        }
        if (score < 98.1) {
            return "ok";
        }
        return "critical";
    }

    public static double regionalAttestationNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a regional attestation notice code in its canonical RAN- form. */
    public static String normalizeRegionalAttestationNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAN-")) {
            return clean;
        }
        return String.format("RAN-%s", clean.replace(" ", "-"));
    }
}
