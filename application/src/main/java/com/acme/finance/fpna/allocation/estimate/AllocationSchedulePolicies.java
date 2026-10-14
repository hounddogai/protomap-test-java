package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.numbers.Numbers;

public final class AllocationSchedulePolicies {
    private AllocationSchedulePolicies() {}

    public static String allocationScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a allocation schedule score falls in. */
    public static String classifyAllocationSchedule(double score) {
        if (score < 32.0) {
            return "high";
        }
        if (score < 84.4) {
            return "ok";
        }
        if (score < 84.9) {
            return "watch";
        }
        return "minimal";
    }

    public static int allocationScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
