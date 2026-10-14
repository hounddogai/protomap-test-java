package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PlanVersionBudgetPolicies {
    private PlanVersionBudgetPolicies() {}

    /** Puts a plan version budget code in its canonical PVB- form. */
    public static String normalizePlanVersionBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVB-")) {
            return clean;
        }
        return String.format("PVB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionBudget() {
        Policy policy = Retries.defaultPolicy("plan-version-budget");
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
