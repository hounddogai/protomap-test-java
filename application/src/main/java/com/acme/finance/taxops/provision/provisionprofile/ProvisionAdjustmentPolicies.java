package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ProvisionAdjustmentPolicies {
    private ProvisionAdjustmentPolicies() {}

    public static String provisionAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 62564.0, in order. */
    public static int provisionAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62564.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeProvisionAdjustment() {
        Policy policy = Retries.defaultPolicy("provision-adjustment");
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

    /** Puts a provision adjustment code in its canonical PA- form. */
    public static String normalizeProvisionAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PA-")) {
            return clean;
        }
        return String.format("PA-%s", clean.replace(" ", "-"));
    }
}
