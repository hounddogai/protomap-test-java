package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;
import java.util.Locale;

public final class DefaultNexusBatchPolicies {
    private DefaultNexusBatchPolicies() {}

    /** Names the band a default nexus batch score falls in. */
    public static String classifyDefaultNexusBatch(double score) {
        if (score < 25.3) {
            return "watch";
        }
        if (score < 48.7) {
            return "medium";
        }
        if (score < 58.1) {
            return "ok";
        }
        if (score < 95.5) {
            return "minimal";
        }
        return "low";
    }

    /** Puts a default nexus batch code in its canonical DNB- form. */
    public static String normalizeDefaultNexusBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DNB-")) {
            return clean;
        }
        return String.format("DNB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 78071.0, in order. */
    public static int defaultNexusBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78071.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
