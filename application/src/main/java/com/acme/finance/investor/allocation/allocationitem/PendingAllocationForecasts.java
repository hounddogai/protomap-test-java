package com.acme.finance.investor.allocation.allocationitem;

public final class PendingAllocationForecasts {
    private PendingAllocationForecasts() {}

    /** Starts a pending allocation forecast in status open. */
    public static PendingAllocationForecast newPendingAllocationForecast(String code, String label) {
        return new PendingAllocationForecast(
                code,
                label,
                0.0,
                0,
                0,
                "",
                false,
                0.0,
                "",
                "",
                PendingAllocationForecastStatus.OPEN);
    }
}
