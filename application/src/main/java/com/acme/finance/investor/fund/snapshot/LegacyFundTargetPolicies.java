package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LegacyFundTargetPolicies {
    private LegacyFundTargetPolicies() {}

    /** Puts a legacy fund target code in its canonical LFT- form. */
    public static String normalizeLegacyFundTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LFT-")) {
            return clean;
        }
        return String.format("LFT-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyFundTarget() {
        Policy policy = Retries.defaultPolicy("legacy-fund-target");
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
