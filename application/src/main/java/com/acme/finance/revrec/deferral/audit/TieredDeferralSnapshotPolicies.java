package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class TieredDeferralSnapshotPolicies {
    private TieredDeferralSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredDeferralSnapshot() {
        Policy policy = Retries.defaultPolicy("tiered-deferral-snapshot");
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

    public static int tieredDeferralSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 46949.0, in order. */
    public static int tieredDeferralSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 46949.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a tiered deferral snapshot code in its canonical TDS- form. */
    public static String normalizeTieredDeferralSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TDS-")) {
            return clean;
        }
        return String.format("TDS-%s", clean.replace(" ", "-"));
    }
}
