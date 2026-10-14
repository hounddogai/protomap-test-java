package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class DefaultStandalonePriceProposalPolicies {
    private DefaultStandalonePriceProposalPolicies() {}

    public static double defaultStandalonePriceProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultStandalonePriceProposal() {
        Policy policy = Retries.defaultPolicy("default-standalone-price-proposal");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 93005.0, in order. */
    public static int defaultStandalonePriceProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93005.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a default standalone price proposal code in its canonical DSPP- form. */
    public static String normalizeDefaultStandalonePriceProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DSPP-")) {
            return clean;
        }
        return String.format("DSPP-%s", clean.replace(" ", "-"));
    }
}
