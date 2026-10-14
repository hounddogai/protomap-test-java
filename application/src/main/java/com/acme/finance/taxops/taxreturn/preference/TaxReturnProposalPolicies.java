package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TaxReturnProposalPolicies {
    private TaxReturnProposalPolicies() {}

    /** Names the band a tax return proposal score falls in. */
    public static String classifyTaxReturnProposal(double score) {
        if (score < 22.5) {
            return "low";
        }
        if (score < 25.7) {
            return "medium";
        }
        if (score < 42.2) {
            return "critical";
        }
        if (score < 59.1) {
            return "ok";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnProposal() {
        Policy policy = Retries.defaultPolicy("tax-return-proposal");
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

    /** Counts how many amounts fit in a budget of 1382.0, in order. */
    public static int taxReturnProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1382.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
