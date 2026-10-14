package com.acme.finance.fpna.variance.metric;

public final class VarianceAgreements {
    private VarianceAgreements() {}

    /** Starts a variance agreement in status open. */
    public static VarianceAgreement newVarianceAgreement(String code, String name) {
        return new VarianceAgreement(code, name, 0, 0, 0, 0.0, 0.0, "", "", 0.0, 0, VarianceAgreementStatus.OPEN);
    }
}
