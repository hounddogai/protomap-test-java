package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ConsolidationRulePolicies {
    private ConsolidationRulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeConsolidationRule() {
        Policy policy = Retries.defaultPolicy("consolidation-rule");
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

    /** Puts a consolidation rule code in its canonical CR- form. */
    public static String normalizeConsolidationRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CR-")) {
            return clean;
        }
        return String.format("CR-%s", clean.replace(" ", "-"));
    }
}
