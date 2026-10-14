package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CappedAllocationDraftPolicies {
    private CappedAllocationDraftPolicies() {}

    /** Puts a capped allocation draft code in its canonical CAD- form. */
    public static String normalizeCappedAllocationDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CAD-")) {
            return clean;
        }
        return String.format("CAD-%s", clean.replace(" ", "-"));
    }

    public static String cappedAllocationDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
