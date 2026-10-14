package com.acme.finance.revrec.billing.template;

public final class BillingAgreements {
    private BillingAgreements() {}

    /** Starts a billing agreement in status proposed. */
    public static BillingAgreement newBillingAgreement(String code, String name) {
        return new BillingAgreement(code, name, 0.0, false, 0.0, 0, 0.0, 0, 0.0, BillingAgreementStatus.PROPOSED);
    }
}
