package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredExposureQuotaPolicies {
    private TieredExposureQuotaPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredExposureQuota() {
        Policy policy = Retries.defaultPolicy("tiered-exposure-quota");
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

    /** Puts a tiered exposure quota code in its canonical TEQ- form. */
    public static String normalizeTieredExposureQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TEQ-")) {
            return clean;
        }
        return String.format("TEQ-%s", clean.replace(" ", "-"));
    }
}
