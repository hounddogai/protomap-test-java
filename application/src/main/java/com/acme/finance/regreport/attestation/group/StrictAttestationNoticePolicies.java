package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictAttestationNoticePolicies {
    private StrictAttestationNoticePolicies() {}

    /** Puts a strict attestation notice code in its canonical SAN- form. */
    public static String normalizeStrictAttestationNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SAN-")) {
            return clean;
        }
        return String.format("SAN-%s", clean.replace(" ", "-"));
    }

    public static String strictAttestationNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
