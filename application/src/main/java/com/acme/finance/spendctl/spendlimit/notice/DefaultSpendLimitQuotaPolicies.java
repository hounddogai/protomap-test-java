package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultSpendLimitQuotaPolicies {
    private DefaultSpendLimitQuotaPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultSpendLimitQuota() {
        Policy policy = Retries.defaultPolicy("default-spend-limit-quota");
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

    /** Puts a default spend limit quota code in its canonical DSLQ- form. */
    public static String normalizeDefaultSpendLimitQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DSLQ-")) {
            return clean;
        }
        return String.format("DSLQ-%s", clean.replace(" ", "-"));
    }
}
