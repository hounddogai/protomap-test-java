package com.acme.finance.investor.fund.fundsnapshot;

import java.util.List;
import java.util.Locale;

public final class StrictFundSnapshotPolicies {
    private StrictFundSnapshotPolicies() {}

    /** Puts a strict fund snapshot code in its canonical SFS- form. */
    public static String normalizeStrictFundSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFS-")) {
            return clean;
        }
        return String.format("SFS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 48455.0, in order. */
    public static int strictFundSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48455.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int strictFundSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
