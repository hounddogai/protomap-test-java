package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ExposureQuotaPolicies {
    private ExposureQuotaPolicies() {}

    public static String exposureQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a exposure quota code in its canonical EQ- form. */
    public static String normalizeExposureQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EQ-")) {
            return clean;
        }
        return String.format("EQ-%s", clean.replace(" ", "-"));
    }
}
