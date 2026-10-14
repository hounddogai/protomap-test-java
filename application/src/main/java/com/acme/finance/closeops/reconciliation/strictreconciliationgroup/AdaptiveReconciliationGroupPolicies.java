package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class AdaptiveReconciliationGroupPolicies {
    private AdaptiveReconciliationGroupPolicies() {}

    /** Counts how many amounts fit in a budget of 45571.0, in order. */
    public static int adaptiveReconciliationGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45571.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive reconciliation group code in its canonical ARG- form. */
    public static String normalizeAdaptiveReconciliationGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ARG-")) {
            return clean;
        }
        return String.format("ARG-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveReconciliationGroup() {
        Policy policy = Retries.defaultPolicy("adaptive-reconciliation-group");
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

    public static double adaptiveReconciliationGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
