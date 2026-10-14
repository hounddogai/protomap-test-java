package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LegacyPlanVersionDraftPolicies {
    private LegacyPlanVersionDraftPolicies() {}

    /** Puts a legacy plan version draft code in its canonical LPVD- form. */
    public static String normalizeLegacyPlanVersionDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPVD-")) {
            return clean;
        }
        return String.format("LPVD-%s", clean.replace(" ", "-"));
    }

    public static double legacyPlanVersionDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyPlanVersionDraft() {
        Policy policy = Retries.defaultPolicy("legacy-plan-version-draft");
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
}
