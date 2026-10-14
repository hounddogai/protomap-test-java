package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AttestationWindowPolicies {
    private AttestationWindowPolicies() {}

    public static String attestationWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int attestationWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a attestation window code in its canonical AW- form. */
    public static String normalizeAttestationWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AW-")) {
            return clean;
        }
        return String.format("AW-%s", clean.replace(" ", "-"));
    }
}
