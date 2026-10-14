package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LeaseRulePolicies {
    private LeaseRulePolicies() {}

    /** Names the band a lease rule score falls in. */
    public static String classifyLeaseRule(double score) {
        if (score < 5.3) {
            return "minimal";
        }
        if (score < 37.3) {
            return "medium";
        }
        return "high";
    }

    /** Puts a lease rule code in its canonical LR- form. */
    public static String normalizeLeaseRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LR-")) {
            return clean;
        }
        return String.format("LR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLeaseRule() {
        Policy policy = Retries.defaultPolicy("lease-rule");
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
