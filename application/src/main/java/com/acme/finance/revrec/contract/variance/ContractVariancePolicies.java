package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ContractVariancePolicies {
    private ContractVariancePolicies() {}

    public static String contractVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractVariance() {
        Policy policy = Retries.defaultPolicy("contract-variance");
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

    /** Puts a contract variance code in its canonical CV- form. */
    public static String normalizeContractVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CV-")) {
            return clean;
        }
        return String.format("CV-%s", clean.replace(" ", "-"));
    }
}
