package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.numbers.Numbers;

public final class ProvisionCyclePolicies {
    private ProvisionCyclePolicies() {}

    public static String provisionCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int provisionCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a provision cycle score falls in. */
    public static String classifyProvisionCycle(double score) {
        if (score < 6.9) {
            return "minimal";
        }
        if (score < 75.5) {
            return "ok";
        }
        if (score < 92.6) {
            return "medium";
        }
        if (score < 96.8) {
            return "high";
        }
        return "watch";
    }
}
