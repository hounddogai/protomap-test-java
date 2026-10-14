package com.acme.finance.fpna.driver.agreement;

public final class DriverAgreements {
    private DriverAgreements() {}

    /** Starts a driver agreement in status draft. */
    public static DriverAgreement newDriverAgreement(String code, String title) {
        return new DriverAgreement(code, title, 0.0, "", 0.0, false, "", 0, DriverAgreementStatus.DRAFT);
    }
}
