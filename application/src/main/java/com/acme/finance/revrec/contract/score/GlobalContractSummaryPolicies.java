package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class GlobalContractSummaryPolicies {
    private GlobalContractSummaryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalContractSummary() {
        Policy policy = Retries.defaultPolicy("global-contract-summary");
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

    /** Puts a global contract summary code in its canonical GCS- form. */
    public static String normalizeGlobalContractSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GCS-")) {
            return clean;
        }
        return String.format("GCS-%s", clean.replace(" ", "-"));
    }

    public static double globalContractSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
