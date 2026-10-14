package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class StrictConsolidationTargetPolicies {
    private StrictConsolidationTargetPolicies() {}

    public static int strictConsolidationTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a strict consolidation target code in its canonical SCT- form. */
    public static String normalizeStrictConsolidationTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCT-")) {
            return clean;
        }
        return String.format("SCT-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictConsolidationTarget() {
        Policy policy = Retries.defaultPolicy("strict-consolidation-target");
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

    /** Counts how many amounts fit in a budget of 1235.0, in order. */
    public static int strictConsolidationTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1235.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
