package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PeriodCloseSlotPolicies {
    private PeriodCloseSlotPolicies() {}

    public static String periodCloseSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int periodCloseSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePeriodCloseSlot() {
        Policy policy = Retries.defaultPolicy("period-close-slot");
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

    /** Puts a period close slot code in its canonical PCS- form. */
    public static String normalizePeriodCloseSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCS-")) {
            return clean;
        }
        return String.format("PCS-%s", clean.replace(" ", "-"));
    }
}
