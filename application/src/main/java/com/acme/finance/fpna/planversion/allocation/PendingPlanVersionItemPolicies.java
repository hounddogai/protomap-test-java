package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingPlanVersionItemPolicies {
    private PendingPlanVersionItemPolicies() {}

    /** Puts a pending plan version item code in its canonical PPVI- form. */
    public static String normalizePendingPlanVersionItemCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPVI-")) {
            return clean;
        }
        return String.format("PPVI-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingPlanVersionItem() {
        Policy policy = Retries.defaultPolicy("pending-plan-version-item");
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
}
