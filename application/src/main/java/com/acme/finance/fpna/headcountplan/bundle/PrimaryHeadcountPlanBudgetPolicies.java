package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PrimaryHeadcountPlanBudgetPolicies {
    private PrimaryHeadcountPlanBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryHeadcountPlanBudget() {
        Policy policy = Retries.defaultPolicy("primary-headcount-plan-budget");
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

    public static int primaryHeadcountPlanBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a primary headcount plan budget code in its canonical PHPB- form. */
    public static String normalizePrimaryHeadcountPlanBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PHPB-")) {
            return clean;
        }
        return String.format("PHPB-%s", clean.replace(" ", "-"));
    }
}
