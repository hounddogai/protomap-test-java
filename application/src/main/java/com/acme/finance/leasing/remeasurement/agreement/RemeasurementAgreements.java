package com.acme.finance.leasing.remeasurement.agreement;

public final class RemeasurementAgreements {
    private RemeasurementAgreements() {}

    /** Starts a remeasurement agreement in status draft. */
    public static RemeasurementAgreement newRemeasurementAgreement(String code, String title) {
        return new RemeasurementAgreement(code, title, "", 0.0, 0, "", 0, RemeasurementAgreementStatus.DRAFT);
    }
}
