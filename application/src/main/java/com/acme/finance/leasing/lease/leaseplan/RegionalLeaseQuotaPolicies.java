package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RegionalLeaseQuotaPolicies {
    private RegionalLeaseQuotaPolicies() {}

    /** Puts a regional lease quota code in its canonical RLQ- form. */
    public static String normalizeRegionalLeaseQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RLQ-")) {
            return clean;
        }
        return String.format("RLQ-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalLeaseQuota() {
        Policy policy = Retries.defaultPolicy("regional-lease-quota");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double regionalLeaseQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.22;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a regional lease quota score falls in. */
    public static String classifyRegionalLeaseQuota(double score) {
        if (score < 20.9) {
            return "minimal";
        }
        if (score < 71.4) {
            return "medium";
        }
        if (score < 91.3) {
            return "high";
        }
        if (score < 94.4) {
            return "critical";
        }
        return "watch";
    }
}
