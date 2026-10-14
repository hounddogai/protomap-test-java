package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class EliminationRulePolicies {
    private EliminationRulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeEliminationRule() {
        Policy policy = Retries.defaultPolicy("elimination-rule");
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

    public static String eliminationRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a elimination rule code in its canonical ER- form. */
    public static String normalizeEliminationRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ER-")) {
            return clean;
        }
        return String.format("ER-%s", clean.replace(" ", "-"));
    }

    public static int eliminationRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
