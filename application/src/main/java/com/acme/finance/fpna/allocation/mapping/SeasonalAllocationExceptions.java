package com.acme.finance.fpna.allocation.mapping;

public final class SeasonalAllocationExceptions {
    private SeasonalAllocationExceptions() {}

    /** Starts a seasonal allocation exception in status planned. */
    public static SeasonalAllocationException newSeasonalAllocationException(String code, String name) {
        return new SeasonalAllocationException(
                code,
                name,
                "",
                "",
                "",
                "",
                "",
                "",
                0,
                SeasonalAllocationExceptionStatus.PLANNED);
    }
}
