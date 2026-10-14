package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LenientPeriodCloseRulePolicies {
    private LenientPeriodCloseRulePolicies() {}

    public static double lenientPeriodCloseRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a lenient period close rule score falls in. */
    public static String classifyLenientPeriodCloseRule(double score) {
        if (score < 22.8) {
            return "watch";
        }
        if (score < 90.0) {
            return "low";
        }
        if (score < 92.6) {
            return "elevated";
        }
        return "medium";
    }

    /** Puts a lenient period close rule code in its canonical LPCR- form. */
    public static String normalizeLenientPeriodCloseRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPCR-")) {
            return clean;
        }
        return String.format("LPCR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientPeriodCloseRule() {
        Policy policy = Retries.defaultPolicy("lenient-period-close-rule");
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
}
