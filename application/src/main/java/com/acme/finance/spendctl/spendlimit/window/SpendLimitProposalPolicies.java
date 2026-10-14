package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class SpendLimitProposalPolicies {
    private SpendLimitProposalPolicies() {}

    public static String spendLimitProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a spend limit proposal code in its canonical SLP- form. */
    public static String normalizeSpendLimitProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLP-")) {
            return clean;
        }
        return String.format("SLP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 46317.0, in order. */
    public static int spendLimitProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46317.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitProposal() {
        Policy policy = Retries.defaultPolicy("spend-limit-proposal");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
