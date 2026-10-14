package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingCreditLineQuotaPolicies {
    private PendingCreditLineQuotaPolicies() {}

    /** Puts a pending credit line quota code in its canonical PCLQ- form. */
    public static String normalizePendingCreditLineQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCLQ-")) {
            return clean;
        }
        return String.format("PCLQ-%s", clean.replace(" ", "-"));
    }

    /** Names the band a pending credit line quota score falls in. */
    public static String classifyPendingCreditLineQuota(double score) {
        if (score < 68.7) {
            return "high";
        }
        if (score < 69.8) {
            return "elevated";
        }
        if (score < 94.7) {
            return "minimal";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingCreditLineQuota() {
        Policy policy = Retries.defaultPolicy("pending-credit-line-quota");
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
}
