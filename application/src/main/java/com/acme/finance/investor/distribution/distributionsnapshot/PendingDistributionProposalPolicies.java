package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PendingDistributionProposalPolicies {
    private PendingDistributionProposalPolicies() {}

    /** Counts how many amounts fit in a budget of 36563.0, in order. */
    public static int pendingDistributionProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 36563.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending distribution proposal code in its canonical PDP- form. */
    public static String normalizePendingDistributionProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PDP-")) {
            return clean;
        }
        return String.format("PDP-%s", clean.replace(" ", "-"));
    }

    public static int pendingDistributionProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static double pendingDistributionProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
