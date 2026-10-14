package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class LegacyHeadcountPlanTierPolicies {
    private LegacyHeadcountPlanTierPolicies() {}

    /** Puts a legacy headcount plan tier code in its canonical LHPT- form. */
    public static String normalizeLegacyHeadcountPlanTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LHPT-")) {
            return clean;
        }
        return String.format("LHPT-%s", clean.replace(" ", "-"));
    }

    public static int legacyHeadcountPlanTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyHeadcountPlanTier() {
        Policy policy = Retries.defaultPolicy("legacy-headcount-plan-tier");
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

    /** Counts how many amounts fit in a budget of 61895.0, in order. */
    public static int legacyHeadcountPlanTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61895.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
