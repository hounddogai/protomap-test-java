package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FundExceptionPolicies {
    private FundExceptionPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFundException() {
        Policy policy = Retries.defaultPolicy("fund-exception");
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

    /** Puts a fund exception code in its canonical FE- form. */
    public static String normalizeFundExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FE-")) {
            return clean;
        }
        return String.format("FE-%s", clean.replace(" ", "-"));
    }
}
