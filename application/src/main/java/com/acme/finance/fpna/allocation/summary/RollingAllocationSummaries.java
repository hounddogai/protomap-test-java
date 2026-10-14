package com.acme.finance.fpna.allocation.summary;

public final class RollingAllocationSummaries {
    private RollingAllocationSummaries() {}

    /** Starts a rolling allocation summary in status proposed. */
    public static RollingAllocationSummary newRollingAllocationSummary(String code, String label) {
        return new RollingAllocationSummary(
                code,
                label,
                0.0,
                0,
                0,
                "",
                "",
                "",
                RollingAllocationSummaryStatus.PROPOSED);
    }
}
