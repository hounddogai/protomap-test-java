package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StrictPolicyBreachWindowPolicies {
    private StrictPolicyBreachWindowPolicies() {}

    public static int strictPolicyBreachWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static String strictPolicyBreachWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a strict policy breach window code in its canonical SPBW- form. */
    public static String normalizeStrictPolicyBreachWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPBW-")) {
            return clean;
        }
        return String.format("SPBW-%s", clean.replace(" ", "-"));
    }
}
