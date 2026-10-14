package com.acme.finance.credit.limitbreach.batch;

public final class RegionalLimitBreachAgreements {
    private RegionalLimitBreachAgreements() {}

    /** Starts a regional limit breach agreement in status planned. */
    public static RegionalLimitBreachAgreement newRegionalLimitBreachAgreement(String code, String title) {
        return new RegionalLimitBreachAgreement(
                code,
                title,
                "",
                0,
                "",
                false,
                "",
                0,
                "",
                "",
                RegionalLimitBreachAgreementStatus.PLANNED);
    }
}
