package com.acme.finance.taxops.provision.provisionprofile;

public final class RollingProvisionAgreements {
    private RollingProvisionAgreements() {}

    /** Starts a rolling provision agreement in status proposed. */
    public static RollingProvisionAgreement newRollingProvisionAgreement(String code, String name) {
        return new RollingProvisionAgreement(
                code,
                name,
                "",
                "",
                "",
                0,
                false,
                "",
                false,
                "",
                0.0,
                RollingProvisionAgreementStatus.PROPOSED);
    }
}
