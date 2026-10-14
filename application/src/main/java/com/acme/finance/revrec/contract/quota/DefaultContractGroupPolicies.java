package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultContractGroupPolicies {
    private DefaultContractGroupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultContractGroup() {
        Policy policy = Retries.defaultPolicy("default-contract-group");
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

    public static String defaultContractGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a default contract group code in its canonical DCG- form. */
    public static String normalizeDefaultContractGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DCG-")) {
            return clean;
        }
        return String.format("DCG-%s", clean.replace(" ", "-"));
    }

    public static double defaultContractGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
