package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceAllocationPolicies {
    private StandalonePriceAllocationPolicies() {}

    public static String standalonePriceAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceAllocation() {
        Policy policy = Retries.defaultPolicy("standalone-price-allocation");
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

    /** Puts a standalone price allocation code in its canonical SPA- form. */
    public static String normalizeStandalonePriceAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPA-")) {
            return clean;
        }
        return String.format("SPA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 79821.0, in order. */
    public static int standalonePriceAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79821.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
