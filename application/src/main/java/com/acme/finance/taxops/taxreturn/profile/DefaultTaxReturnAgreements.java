package com.acme.finance.taxops.taxreturn.profile;

public final class DefaultTaxReturnAgreements {
    private DefaultTaxReturnAgreements() {}

    /** Starts a default tax return agreement in status open. */
    public static DefaultTaxReturnAgreement newDefaultTaxReturnAgreement(String code, String name) {
        return new DefaultTaxReturnAgreement(
                code,
                name,
                0,
                0.0,
                0,
                "",
                "",
                0.0,
                false,
                "",
                0.0,
                DefaultTaxReturnAgreementStatus.OPEN);
    }
}
