package com.acme.finance.revrec.contract.window;

public final class BatchedContractForecasts {
    private BatchedContractForecasts() {}

    /** Starts a batched contract forecast in status proposed. */
    public static BatchedContractForecast newBatchedContractForecast(String code, String name) {
        return new BatchedContractForecast(
                code,
                name,
                0.0,
                "",
                "",
                "",
                0,
                0.0,
                0,
                BatchedContractForecastStatus.PROPOSED);
    }
}
