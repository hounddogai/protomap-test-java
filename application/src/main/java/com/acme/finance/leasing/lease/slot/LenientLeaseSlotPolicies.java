package com.acme.finance.leasing.lease.slot;

import java.util.List;
import java.util.Locale;

public final class LenientLeaseSlotPolicies {
    private LenientLeaseSlotPolicies() {}

    /** Counts how many amounts fit in a budget of 50129.0, in order. */
    public static int lenientLeaseSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50129.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientLeaseSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a lenient lease slot code in its canonical LLS- form. */
    public static String normalizeLenientLeaseSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LLS-")) {
            return clean;
        }
        return String.format("LLS-%s", clean.replace(" ", "-"));
    }
}
