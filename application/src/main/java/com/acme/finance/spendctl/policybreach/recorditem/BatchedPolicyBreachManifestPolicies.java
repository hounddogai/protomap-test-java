package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class BatchedPolicyBreachManifestPolicies {
    private BatchedPolicyBreachManifestPolicies() {}

    public static double batchedPolicyBreachManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedPolicyBreachManifest() {
        Policy policy = Retries.defaultPolicy("batched-policy-breach-manifest");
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

    /** Puts a batched policy breach manifest code in its canonical BPBM- form. */
    public static String normalizeBatchedPolicyBreachManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPBM-")) {
            return clean;
        }
        return String.format("BPBM-%s", clean.replace(" ", "-"));
    }
}
