package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AccrualQuotaPolicies {
    private AccrualQuotaPolicies() {}

    /** Names the band a accrual quota score falls in. */
    public static String classifyAccrualQuota(double score) {
        if (score < 6.4) {
            return "elevated";
        }
        if (score < 22.2) {
            return "low";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualQuota() {
        Policy policy = Retries.defaultPolicy("accrual-quota");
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

    /** Puts a accrual quota code in its canonical AQ- form. */
    public static String normalizeAccrualQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AQ-")) {
            return clean;
        }
        return String.format("AQ-%s", clean.replace(" ", "-"));
    }

    public static double accrualQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
