package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class HeadcountPlanCheckpointPolicies {
    private HeadcountPlanCheckpointPolicies() {}

    public static String headcountPlanCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeHeadcountPlanCheckpoint() {
        Policy policy = Retries.defaultPolicy("headcount-plan-checkpoint");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a headcount plan checkpoint code in its canonical HPC- form. */
    public static String normalizeHeadcountPlanCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPC-")) {
            return clean;
        }
        return String.format("HPC-%s", clean.replace(" ", "-"));
    }
}
