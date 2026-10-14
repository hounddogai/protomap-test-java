package com.acme.finance.cashmgmt.forecast.budget;

public final class BatchedForecastExceptions {
    private BatchedForecastExceptions() {}

    /** Starts a batched forecast exception in status requested. */
    public static BatchedForecastException newBatchedForecastException(String code, String name) {
        return new BatchedForecastException(
                code,
                name,
                "",
                0,
                "",
                "",
                "",
                0.0,
                BatchedForecastExceptionStatus.REQUESTED);
    }
}
