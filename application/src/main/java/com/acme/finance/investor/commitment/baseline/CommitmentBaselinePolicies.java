package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CommitmentBaselinePolicies {
    private CommitmentBaselinePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCommitmentBaseline() {
        Policy policy = Retries.defaultPolicy("commitment-baseline");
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

    public static double commitmentBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String commitmentBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a commitment baseline code in its canonical CB- form. */
    public static String normalizeCommitmentBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CB-")) {
            return clean;
        }
        return String.format("CB-%s", clean.replace(" ", "-"));
    }
}
