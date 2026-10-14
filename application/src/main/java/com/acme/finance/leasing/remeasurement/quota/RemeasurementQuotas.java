package com.acme.finance.leasing.remeasurement.quota;

public final class RemeasurementQuotas {
    private RemeasurementQuotas() {}

    /** Starts a remeasurement quota in status idle. */
    public static RemeasurementQuota newRemeasurementQuota(String code, String name) {
        return new RemeasurementQuota(code, name, "", 0, "", 0.0, 0, RemeasurementQuotaStatus.IDLE);
    }
}
