package com.acme.finance.taxops.provision.schedule;

public final class ProvisionAgreements {
    private ProvisionAgreements() {}

    /** Starts a provision agreement in status created. */
    public static ProvisionAgreement newProvisionAgreement(String code, String name) {
        return new ProvisionAgreement(code, name, 0.0, 0, 0, "", 0, "", 0.0, 0, ProvisionAgreementStatus.CREATED);
    }
}
