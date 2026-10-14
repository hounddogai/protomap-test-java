package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AmortizationQuotaPolicies {
    private AmortizationQuotaPolicies() {}

    public static int amortizationQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a amortization quota code in its canonical AQ- form. */
    public static String normalizeAmortizationQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AQ-")) {
            return clean;
        }
        return String.format("AQ-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAmortizationQuota() {
        Policy policy = Retries.defaultPolicy("amortization-quota");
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
}
