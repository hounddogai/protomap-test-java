package com.acme.finance.investor.distribution.policy;

public final class DistributionAgreements {
    private DistributionAgreements() {}

    /** Starts a distribution agreement in status draft. */
    public static DistributionAgreement newDistributionAgreement(String code, String label) {
        return new DistributionAgreement(code, label, "", "", false, 0, "", DistributionAgreementStatus.DRAFT);
    }
}
