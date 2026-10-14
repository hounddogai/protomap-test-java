package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ReconciliationQuotaPolicies {
    private ReconciliationQuotaPolicies() {}

    /** Puts a reconciliation quota code in its canonical RQ- form. */
    public static String normalizeReconciliationQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RQ-")) {
            return clean;
        }
        return String.format("RQ-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 72970.0, in order. */
    public static int reconciliationQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72970.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String reconciliationQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
