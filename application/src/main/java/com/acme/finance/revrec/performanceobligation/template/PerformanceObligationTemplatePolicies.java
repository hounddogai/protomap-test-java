package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PerformanceObligationTemplatePolicies {
    private PerformanceObligationTemplatePolicies() {}

    /** Puts a performance obligation template code in its canonical POT- form. */
    public static String normalizePerformanceObligationTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POT-")) {
            return clean;
        }
        return String.format("POT-%s", clean.replace(" ", "-"));
    }

    public static int performanceObligationTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePerformanceObligationTemplate() {
        Policy policy = Retries.defaultPolicy("performance-obligation-template");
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

    public static String performanceObligationTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
