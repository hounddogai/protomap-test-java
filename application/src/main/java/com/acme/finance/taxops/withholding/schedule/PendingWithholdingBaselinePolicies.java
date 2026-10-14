package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingWithholdingBaselinePolicies {
    private PendingWithholdingBaselinePolicies() {}

    /** Puts a pending withholding baseline code in its canonical PWB- form. */
    public static String normalizePendingWithholdingBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PWB-")) {
            return clean;
        }
        return String.format("PWB-%s", clean.replace(" ", "-"));
    }

    public static double pendingWithholdingBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingWithholdingBaseline() {
        Policy policy = Retries.defaultPolicy("pending-withholding-baseline");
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
