package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CappedEliminationProposalPolicies {
    private CappedEliminationProposalPolicies() {}

    public static double cappedEliminationProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a capped elimination proposal score falls in. */
    public static String classifyCappedEliminationProposal(double score) {
        if (score < 74.0) {
            return "ok";
        }
        if (score < 98.4) {
            return "medium";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedEliminationProposal() {
        Policy policy = Retries.defaultPolicy("capped-elimination-proposal");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 68005.0, in order. */
    public static int cappedEliminationProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68005.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
