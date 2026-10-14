package com.acme.finance.investor.allocation.allocationwindow;

public final class GlobalAllocationWindowPolicies {
    private GlobalAllocationWindowPolicies() {}

    public static int globalAllocationWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a global allocation window score falls in. */
    public static String classifyGlobalAllocationWindow(double score) {
        if (score < 9.4) {
            return "minimal";
        }
        if (score < 80.6) {
            return "watch";
        }
        if (score < 87.2) {
            return "low";
        }
        return "high";
    }
}
