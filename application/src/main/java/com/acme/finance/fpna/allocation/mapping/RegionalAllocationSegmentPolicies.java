package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class RegionalAllocationSegmentPolicies {
    private RegionalAllocationSegmentPolicies() {}

    public static double regionalAllocationSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 42366.0, in order. */
    public static int regionalAllocationSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 42366.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalAllocationSegment() {
        Policy policy = Retries.defaultPolicy("regional-allocation-segment");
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

    /** Puts a regional allocation segment code in its canonical RAS- form. */
    public static String normalizeRegionalAllocationSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAS-")) {
            return clean;
        }
        return String.format("RAS-%s", clean.replace(" ", "-"));
    }
}
