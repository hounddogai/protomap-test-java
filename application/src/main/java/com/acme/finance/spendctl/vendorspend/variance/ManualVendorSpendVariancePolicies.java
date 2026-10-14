package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;
import java.util.Locale;

public final class ManualVendorSpendVariancePolicies {
    private ManualVendorSpendVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 26185.0, in order. */
    public static int manualVendorSpendVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 26185.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a manual vendor spend variance code in its canonical MVSV- form. */
    public static String normalizeManualVendorSpendVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MVSV-")) {
            return clean;
        }
        return String.format("MVSV-%s", clean.replace(" ", "-"));
    }
}
