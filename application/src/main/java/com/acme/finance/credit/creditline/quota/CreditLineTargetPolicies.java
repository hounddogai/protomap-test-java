package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class CreditLineTargetPolicies {
    private CreditLineTargetPolicies() {}

    /** Puts a credit line target code in its canonical CLT- form. */
    public static String normalizeCreditLineTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLT-")) {
            return clean;
        }
        return String.format("CLT-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineTarget() {
        Policy policy = Retries.defaultPolicy("credit-line-target");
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

    /** Counts how many amounts fit in a budget of 94673.0, in order. */
    public static int creditLineTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94673.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a credit line target score falls in. */
    public static String classifyCreditLineTarget(double score) {
        if (score < 42.9) {
            return "low";
        }
        if (score < 48.5) {
            return "critical";
        }
        return "watch";
    }
}
