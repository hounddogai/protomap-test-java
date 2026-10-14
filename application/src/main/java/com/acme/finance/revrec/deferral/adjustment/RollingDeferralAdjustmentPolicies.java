package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RollingDeferralAdjustmentPolicies {
    private RollingDeferralAdjustmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingDeferralAdjustment() {
        Policy policy = Retries.defaultPolicy("rolling-deferral-adjustment");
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

    /** Puts a rolling deferral adjustment code in its canonical RDA- form. */
    public static String normalizeRollingDeferralAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RDA-")) {
            return clean;
        }
        return String.format("RDA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a rolling deferral adjustment score falls in. */
    public static String classifyRollingDeferralAdjustment(double score) {
        if (score < 17.1) {
            return "medium";
        }
        if (score < 65.6) {
            return "watch";
        }
        return "ok";
    }
}
