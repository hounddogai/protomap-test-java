package com.acme.finance.cashmgmt.forecast.adjustment;

public final class BatchedForecastAgreements {
    private BatchedForecastAgreements() {}

    /** Starts a batched forecast agreement in status planned. */
    public static BatchedForecastAgreement newBatchedForecastAgreement(String code, String name) {
        return new BatchedForecastAgreement(code, name, "", "", 0, 0, 0, 0.0, BatchedForecastAgreementStatus.PLANNED);
    }
}
