package com.acme.finance.taxops.provision.agreement;

public final class FallbackProvisionAgreements {
    private FallbackProvisionAgreements() {}

    /** Starts a fallback provision agreement in status draft. */
    public static FallbackProvisionAgreement newFallbackProvisionAgreement(String code, String label) {
        return new FallbackProvisionAgreement(
                code,
                label,
                0.0,
                "",
                0.0,
                "",
                "",
                FallbackProvisionAgreementStatus.DRAFT);
    }
}
