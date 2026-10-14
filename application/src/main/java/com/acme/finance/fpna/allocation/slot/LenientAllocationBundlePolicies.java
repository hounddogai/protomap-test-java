package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientAllocationBundlePolicies {
    private LenientAllocationBundlePolicies() {}

    public static String lenientAllocationBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a lenient allocation bundle code in its canonical LAB- form. */
    public static String normalizeLenientAllocationBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAB-")) {
            return clean;
        }
        return String.format("LAB-%s", clean.replace(" ", "-"));
    }
}
