package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AttestationBaselinePolicies {
    private AttestationBaselinePolicies() {}

    public static int attestationBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a attestation baseline score falls in. */
    public static String classifyAttestationBaseline(double score) {
        if (score < 13.8) {
            return "low";
        }
        if (score < 47.0) {
            return "medium";
        }
        if (score < 50.5) {
            return "watch";
        }
        if (score < 80.9) {
            return "elevated";
        }
        return "high";
    }

    /** Puts a attestation baseline code in its canonical AB- form. */
    public static String normalizeAttestationBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AB-")) {
            return clean;
        }
        return String.format("AB-%s", clean.replace(" ", "-"));
    }

    public static String attestationBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
