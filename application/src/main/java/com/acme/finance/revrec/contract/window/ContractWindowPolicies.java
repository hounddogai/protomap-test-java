package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ContractWindowPolicies {
    private ContractWindowPolicies() {}

    public static int contractWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String contractWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a contract window code in its canonical CW- form. */
    public static String normalizeContractWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CW-")) {
            return clean;
        }
        return String.format("CW-%s", clean.replace(" ", "-"));
    }
}
