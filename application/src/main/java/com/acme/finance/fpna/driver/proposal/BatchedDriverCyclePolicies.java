package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedDriverCyclePolicies {
    private BatchedDriverCyclePolicies() {}

    /** Puts a batched driver cycle code in its canonical BDC- form. */
    public static String normalizeBatchedDriverCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BDC-")) {
            return clean;
        }
        return String.format("BDC-%s", clean.replace(" ", "-"));
    }

    public static String batchedDriverCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedDriverCycle() {
        Policy policy = Retries.defaultPolicy("batched-driver-cycle");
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
}
