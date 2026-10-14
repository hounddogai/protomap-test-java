package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WithholdingManifestPolicies {
    private WithholdingManifestPolicies() {}

    /** Puts a withholding manifest code in its canonical WM- form. */
    public static String normalizeWithholdingManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WM-")) {
            return clean;
        }
        return String.format("WM-%s", clean.replace(" ", "-"));
    }

    public static double withholdingManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
