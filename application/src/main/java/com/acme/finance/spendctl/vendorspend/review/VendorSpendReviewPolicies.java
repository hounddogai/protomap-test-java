package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class VendorSpendReviewPolicies {
    private VendorSpendReviewPolicies() {}

    /** Puts a vendor spend review code in its canonical VSR- form. */
    public static String normalizeVendorSpendReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSR-")) {
            return clean;
        }
        return String.format("VSR-%s", clean.replace(" ", "-"));
    }

    public static String vendorSpendReviewBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 99420.0, in order. */
    public static int vendorSpendReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99420.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
