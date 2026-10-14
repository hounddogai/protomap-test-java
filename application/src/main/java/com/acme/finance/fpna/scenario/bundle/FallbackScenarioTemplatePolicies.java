package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackScenarioTemplatePolicies {
    private FallbackScenarioTemplatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackScenarioTemplate() {
        Policy policy = Retries.defaultPolicy("fallback-scenario-template");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a fallback scenario template code in its canonical FST- form. */
    public static String normalizeFallbackScenarioTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FST-")) {
            return clean;
        }
        return String.format("FST-%s", clean.replace(" ", "-"));
    }

    public static int fallbackScenarioTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
