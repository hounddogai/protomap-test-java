package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class NexusBudgetPolicies {
    private NexusBudgetPolicies() {}

    public static String nexusBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a nexus budget code in its canonical NB- form. */
    public static String normalizeNexusBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NB-")) {
            return clean;
        }
        return String.format("NB-%s", clean.replace(" ", "-"));
    }
}
