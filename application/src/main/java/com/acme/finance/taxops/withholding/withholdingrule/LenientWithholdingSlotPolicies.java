package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientWithholdingSlotPolicies {
    private LenientWithholdingSlotPolicies() {}

    /** Puts a lenient withholding slot code in its canonical LWS- form. */
    public static String normalizeLenientWithholdingSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LWS-")) {
            return clean;
        }
        return String.format("LWS-%s", clean.replace(" ", "-"));
    }

    public static String lenientWithholdingSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
