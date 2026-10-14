package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduledCreditLineManifestPolicies {
    private ScheduledCreditLineManifestPolicies() {}

    /** Puts a scheduled credit line manifest code in its canonical SCLM- form. */
    public static String normalizeScheduledCreditLineManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCLM-")) {
            return clean;
        }
        return String.format("SCLM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 4270.0, in order. */
    public static int scheduledCreditLineManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 4270.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String scheduledCreditLineManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledCreditLineManifest() {
        Policy policy = Retries.defaultPolicy("scheduled-credit-line-manifest");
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
