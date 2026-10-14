package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class DefaultScenarioProposalPolicies {
    private DefaultScenarioProposalPolicies() {}

    public static double defaultScenarioProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.19;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a default scenario proposal score falls in. */
    public static String classifyDefaultScenarioProposal(double score) {
        if (score < 22.2) {
            return "high";
        }
        if (score < 58.1) {
            return "medium";
        }
        if (score < 73.3) {
            return "watch";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultScenarioProposal() {
        Policy policy = Retries.defaultPolicy("default-scenario-proposal");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 41689.0, in order. */
    public static int defaultScenarioProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41689.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
