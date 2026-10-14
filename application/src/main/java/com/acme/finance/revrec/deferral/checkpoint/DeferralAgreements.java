package com.acme.finance.revrec.deferral.checkpoint;

public final class DeferralAgreements {
    private DeferralAgreements() {}

    /** Starts a deferral agreement in status idle. */
    public static DeferralAgreement newDeferralAgreement(String code, String name) {
        return new DeferralAgreement(code, name, "", 0, 0.0, 0, 0.0, 0.0, "", DeferralAgreementStatus.IDLE);
    }
}
