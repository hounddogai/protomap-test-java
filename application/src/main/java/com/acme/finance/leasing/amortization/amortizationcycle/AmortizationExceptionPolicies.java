package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AmortizationExceptionPolicies {
    private AmortizationExceptionPolicies() {}

    /** Puts a amortization exception code in its canonical AE- form. */
    public static String normalizeAmortizationExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AE-")) {
            return clean;
        }
        return String.format("AE-%s", clean.replace(" ", "-"));
    }

    public static String amortizationExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
