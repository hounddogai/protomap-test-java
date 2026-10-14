package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PendingCollateralThresholdPolicies {
    private PendingCollateralThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingCollateralThreshold() {
        Policy policy = Retries.defaultPolicy("pending-collateral-threshold");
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

    /** Counts how many amounts fit in a budget of 38675.0, in order. */
    public static int pendingCollateralThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38675.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String pendingCollateralThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a pending collateral threshold code in its canonical PCT- form. */
    public static String normalizePendingCollateralThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCT-")) {
            return clean;
        }
        return String.format("PCT-%s", clean.replace(" ", "-"));
    }
}
