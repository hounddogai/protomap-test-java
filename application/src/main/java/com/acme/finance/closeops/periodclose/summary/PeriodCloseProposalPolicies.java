package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseProposalPolicies {
    private PeriodCloseProposalPolicies() {}

    /** Counts how many amounts fit in a budget of 48249.0, in order. */
    public static int periodCloseProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48249.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a period close proposal code in its canonical PCP- form. */
    public static String normalizePeriodCloseProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCP-")) {
            return clean;
        }
        return String.format("PCP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a period close proposal score falls in. */
    public static String classifyPeriodCloseProposal(double score) {
        if (score < 22.9) {
            return "medium";
        }
        if (score < 57.4) {
            return "high";
        }
        if (score < 60.3) {
            return "low";
        }
        return "elevated";
    }

    public static double periodCloseProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
