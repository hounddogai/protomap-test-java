package com.acme.finance.fpna.driver.driveragreement;

public final class CappedDriverAgreements {
    private CappedDriverAgreements() {}

    /** Starts a capped driver agreement in status requested. */
    public static CappedDriverAgreement newCappedDriverAgreement(String code, String title) {
        return new CappedDriverAgreement(
                code,
                title,
                0.0,
                "",
                0,
                "",
                "",
                0.0,
                0,
                "",
                "",
                CappedDriverAgreementStatus.REQUESTED);
    }
}
