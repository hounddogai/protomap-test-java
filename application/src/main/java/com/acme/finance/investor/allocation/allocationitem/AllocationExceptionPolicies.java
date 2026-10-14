package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AllocationExceptionPolicies {
    private AllocationExceptionPolicies() {}

    /** Puts a allocation exception code in its canonical AE- form. */
    public static String normalizeAllocationExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AE-")) {
            return clean;
        }
        return String.format("AE-%s", clean.replace(" ", "-"));
    }

    public static String allocationExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
