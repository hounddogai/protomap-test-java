package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AmortizationMilestonePolicies {
    private AmortizationMilestonePolicies() {}

    /** Puts a amortization milestone code in its canonical AM- form. */
    public static String normalizeAmortizationMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AM-")) {
            return clean;
        }
        return String.format("AM-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAmortizationMilestone() {
        Policy policy = Retries.defaultPolicy("amortization-milestone");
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
}
