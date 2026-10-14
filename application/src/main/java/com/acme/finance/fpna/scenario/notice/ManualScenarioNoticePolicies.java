package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ManualScenarioNoticePolicies {
    private ManualScenarioNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualScenarioNotice() {
        Policy policy = Retries.defaultPolicy("manual-scenario-notice");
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

    /** Puts a manual scenario notice code in its canonical MSN- form. */
    public static String normalizeManualScenarioNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MSN-")) {
            return clean;
        }
        return String.format("MSN-%s", clean.replace(" ", "-"));
    }
}
