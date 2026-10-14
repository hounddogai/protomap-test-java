package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ContractBundlePolicies {
    private ContractBundlePolicies() {}

    /** Names the band a contract bundle score falls in. */
    public static String classifyContractBundle(double score) {
        if (score < 25.9) {
            return "elevated";
        }
        if (score < 76.6) {
            return "ok";
        }
        if (score < 88.2) {
            return "low";
        }
        return "high";
    }

    /** Puts a contract bundle code in its canonical CB- form. */
    public static String normalizeContractBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CB-")) {
            return clean;
        }
        return String.format("CB-%s", clean.replace(" ", "-"));
    }

    public static int contractBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractBundle() {
        Policy policy = Retries.defaultPolicy("contract-bundle");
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
}
