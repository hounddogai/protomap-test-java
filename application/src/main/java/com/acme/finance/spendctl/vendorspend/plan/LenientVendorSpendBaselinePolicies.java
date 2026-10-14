package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LenientVendorSpendBaselinePolicies {
    private LenientVendorSpendBaselinePolicies() {}

    public static String lenientVendorSpendBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a lenient vendor spend baseline code in its canonical LVSB- form. */
    public static String normalizeLenientVendorSpendBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LVSB-")) {
            return clean;
        }
        return String.format("LVSB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 74098.0, in order. */
    public static int lenientVendorSpendBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 74098.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
