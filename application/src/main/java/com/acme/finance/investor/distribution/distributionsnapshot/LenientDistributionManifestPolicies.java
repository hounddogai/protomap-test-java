package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LenientDistributionManifestPolicies {
    private LenientDistributionManifestPolicies() {}

    /** Puts a lenient distribution manifest code in its canonical LDM- form. */
    public static String normalizeLenientDistributionManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LDM-")) {
            return clean;
        }
        return String.format("LDM-%s", clean.replace(" ", "-"));
    }

    public static double lenientDistributionManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 54625.0, in order. */
    public static int lenientDistributionManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54625.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientDistributionManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
