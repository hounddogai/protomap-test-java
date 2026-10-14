package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingTaxLotDraftPolicies {
    private PendingTaxLotDraftPolicies() {}

    public static double pendingTaxLotDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.1;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingTaxLotDraft() {
        Policy policy = Retries.defaultPolicy("pending-tax-lot-draft");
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

    /** Puts a pending tax lot draft code in its canonical PTLD- form. */
    public static String normalizePendingTaxLotDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PTLD-")) {
            return clean;
        }
        return String.format("PTLD-%s", clean.replace(" ", "-"));
    }

    /** Names the band a pending tax lot draft score falls in. */
    public static String classifyPendingTaxLotDraft(double score) {
        if (score < 9.0) {
            return "high";
        }
        if (score < 28.9) {
            return "critical";
        }
        return "watch";
    }
}
