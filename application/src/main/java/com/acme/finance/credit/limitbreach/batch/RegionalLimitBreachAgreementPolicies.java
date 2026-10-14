package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RegionalLimitBreachAgreementPolicies {
    private RegionalLimitBreachAgreementPolicies() {}

    /** Puts a regional limit breach agreement code in its canonical RLBA- form. */
    public static String normalizeRegionalLimitBreachAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RLBA-")) {
            return clean;
        }
        return String.format("RLBA-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalLimitBreachAgreement() {
        Policy policy = Retries.defaultPolicy("regional-limit-breach-agreement");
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

    public static int regionalLimitBreachAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
