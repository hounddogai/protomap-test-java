package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PerformanceObligationAgreementPolicies {
    private PerformanceObligationAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePerformanceObligationAgreement() {
        Policy policy = Retries.defaultPolicy("performance-obligation-agreement");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 2752.0, in order. */
    public static int performanceObligationAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2752.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int performanceObligationAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a performance obligation agreement score falls in. */
    public static String classifyPerformanceObligationAgreement(double score) {
        if (score < 21.5) {
            return "elevated";
        }
        if (score < 22.5) {
            return "ok";
        }
        if (score < 27.1) {
            return "low";
        }
        return "watch";
    }
}
