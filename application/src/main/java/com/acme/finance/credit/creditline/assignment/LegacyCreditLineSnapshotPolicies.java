package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LegacyCreditLineSnapshotPolicies {
    private LegacyCreditLineSnapshotPolicies() {}

    public static String legacyCreditLineSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a legacy credit line snapshot code in its canonical LCLS- form. */
    public static String normalizeLegacyCreditLineSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LCLS-")) {
            return clean;
        }
        return String.format("LCLS-%s", clean.replace(" ", "-"));
    }

    public static int legacyCreditLineSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 66220.0, in order. */
    public static int legacyCreditLineSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66220.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
