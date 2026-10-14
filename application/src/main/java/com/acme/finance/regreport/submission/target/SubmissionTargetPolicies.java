package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class SubmissionTargetPolicies {
    private SubmissionTargetPolicies() {}

    public static double submissionTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a submission target score falls in. */
    public static String classifySubmissionTarget(double score) {
        if (score < 9.0) {
            return "critical";
        }
        if (score < 46.5) {
            return "minimal";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSubmissionTarget() {
        Policy policy = Retries.defaultPolicy("submission-target");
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

    /** Counts how many amounts fit in a budget of 75899.0, in order. */
    public static int submissionTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75899.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
