package com.acme.finance.taxops.provision.provisionexception;

public final class BatchedProvisionForecasts {
    private BatchedProvisionForecasts() {}

    /** Starts a batched provision forecast in status requested. */
    public static BatchedProvisionForecast newBatchedProvisionForecast(String code, String label) {
        return new BatchedProvisionForecast(code, label, 0.0, 0.0, 0, "", 0, BatchedProvisionForecastStatus.REQUESTED);
    }
}
