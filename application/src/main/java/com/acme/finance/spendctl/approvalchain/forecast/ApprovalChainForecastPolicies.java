package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ApprovalChainForecastPolicies {
    private ApprovalChainForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainForecast() {
        Policy policy = Retries.defaultPolicy("approval-chain-forecast");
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

    public static String approvalChainForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a approval chain forecast code in its canonical ACF- form. */
    public static String normalizeApprovalChainForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACF-")) {
            return clean;
        }
        return String.format("ACF-%s", clean.replace(" ", "-"));
    }

    /** Names the band a approval chain forecast score falls in. */
    public static String classifyApprovalChainForecast(double score) {
        if (score < 40.7) {
            return "elevated";
        }
        if (score < 58.3) {
            return "critical";
        }
        if (score < 68.0) {
            return "ok";
        }
        return "low";
    }
}
