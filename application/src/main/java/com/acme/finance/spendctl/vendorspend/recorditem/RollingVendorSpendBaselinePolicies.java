package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RollingVendorSpendBaselinePolicies {
    private RollingVendorSpendBaselinePolicies() {}

    /** Puts a rolling vendor spend baseline code in its canonical RVSB- form. */
    public static String normalizeRollingVendorSpendBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RVSB-")) {
            return clean;
        }
        return String.format("RVSB-%s", clean.replace(" ", "-"));
    }

    public static String rollingVendorSpendBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 87764.0, in order. */
    public static int rollingVendorSpendBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87764.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
