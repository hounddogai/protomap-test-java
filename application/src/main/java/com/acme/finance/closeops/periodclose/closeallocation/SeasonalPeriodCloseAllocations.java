package com.acme.finance.closeops.periodclose.closeallocation;

public final class SeasonalPeriodCloseAllocations {
    private SeasonalPeriodCloseAllocations() {}

    /** Starts a seasonal period close allocation in status requested. */
    public static SeasonalPeriodCloseAllocation newSeasonalPeriodCloseAllocation(String code, String title) {
        return new SeasonalPeriodCloseAllocation(
                code,
                title,
                "",
                0,
                "",
                0,
                false,
                SeasonalPeriodCloseAllocationStatus.REQUESTED);
    }
}
