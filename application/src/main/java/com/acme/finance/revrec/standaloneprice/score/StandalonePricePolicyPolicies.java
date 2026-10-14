package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class StandalonePricePolicyPolicies {
    private StandalonePricePolicyPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePricePolicy() {
        Policy policy = Retries.defaultPolicy("standalone-price-policy");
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

    /** Puts a standalone price policy code in its canonical SPP- form. */
    public static String normalizeStandalonePricePolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPP-")) {
            return clean;
        }
        return String.format("SPP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 28611.0, in order. */
    public static int standalonePricePolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28611.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
