package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class CommitmentSchedulePolicies {
    private CommitmentSchedulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCommitmentSchedule() {
        Policy policy = Retries.defaultPolicy("commitment-schedule");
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

    public static double commitmentScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a commitment schedule score falls in. */
    public static String classifyCommitmentSchedule(double score) {
        if (score < 33.8) {
            return "critical";
        }
        if (score < 73.2) {
            return "low";
        }
        if (score < 83.7) {
            return "medium";
        }
        return "elevated";
    }

    public static String commitmentScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
