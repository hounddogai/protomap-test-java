package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;
import java.util.Locale;

public final class TaxLotTargetPolicies {
    private TaxLotTargetPolicies() {}

    /** Puts a tax lot target code in its canonical TLT- form. */
    public static String normalizeTaxLotTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLT-")) {
            return clean;
        }
        return String.format("TLT-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 67947.0, in order. */
    public static int taxLotTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67947.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
