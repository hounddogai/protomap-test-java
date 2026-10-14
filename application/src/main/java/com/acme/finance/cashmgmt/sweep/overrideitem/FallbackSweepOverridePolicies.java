package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackSweepOverridePolicies {
    private FallbackSweepOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackSweepOverride() {
        Policy policy = Retries.defaultPolicy("fallback-sweep-override");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a fallback sweep override code in its canonical FSO- form. */
    public static String normalizeFallbackSweepOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FSO-")) {
            return clean;
        }
        return String.format("FSO-%s", clean.replace(" ", "-"));
    }

    public static int fallbackSweepOverrideSpan(int start, int end) {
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
