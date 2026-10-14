package com.acme.finance.investor.fund.agreement;

public final class FundAgreements {
    private FundAgreements() {}

    /** Starts a fund agreement in status planned. */
    public static FundAgreement newFundAgreement(String code, String title) {
        return new FundAgreement(code, title, 0.0, 0, 0, FundAgreementStatus.PLANNED);
    }
}
