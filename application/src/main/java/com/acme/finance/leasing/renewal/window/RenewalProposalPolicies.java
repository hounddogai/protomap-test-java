package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RenewalProposalPolicies {
    private RenewalProposalPolicies() {}

    public static String renewalProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a renewal proposal code in its canonical RP- form. */
    public static String normalizeRenewalProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RP-")) {
            return clean;
        }
        return String.format("RP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 49072.0, in order. */
    public static int renewalProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49072.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
