package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultContractRequestPolicies {
    private DefaultContractRequestPolicies() {}

    /** Puts a default contract request code in its canonical DCR- form. */
    public static String normalizeDefaultContractRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DCR-")) {
            return clean;
        }
        return String.format("DCR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultContractRequest() {
        Policy policy = Retries.defaultPolicy("default-contract-request");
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
