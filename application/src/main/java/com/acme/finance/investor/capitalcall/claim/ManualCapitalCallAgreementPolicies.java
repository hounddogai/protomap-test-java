package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ManualCapitalCallAgreementPolicies {
    private ManualCapitalCallAgreementPolicies() {}

    public static String manualCapitalCallAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualCapitalCallAgreement() {
        Policy policy = Retries.defaultPolicy("manual-capital-call-agreement");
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

    /** Puts a manual capital call agreement code in its canonical MCCA- form. */
    public static String normalizeManualCapitalCallAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MCCA-")) {
            return clean;
        }
        return String.format("MCCA-%s", clean.replace(" ", "-"));
    }

    public static int manualCapitalCallAgreementSpan(int start, int end) {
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
