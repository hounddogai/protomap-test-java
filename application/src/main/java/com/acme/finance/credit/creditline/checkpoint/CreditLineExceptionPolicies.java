package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CreditLineExceptionPolicies {
    private CreditLineExceptionPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineException() {
        Policy policy = Retries.defaultPolicy("credit-line-exception");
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

    public static int creditLineExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a credit line exception code in its canonical CLE- form. */
    public static String normalizeCreditLineExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLE-")) {
            return clean;
        }
        return String.format("CLE-%s", clean.replace(" ", "-"));
    }
}
