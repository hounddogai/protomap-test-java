package com.acme.finance.leasing.lease.agreement;

public final class LeaseAllocationPolicies {
    private LeaseAllocationPolicies() {}

    public static int leaseAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a lease allocation score falls in. */
    public static String classifyLeaseAllocation(double score) {
        if (score < 38.1) {
            return "watch";
        }
        if (score < 66.4) {
            return "high";
        }
        return "minimal";
    }
}
