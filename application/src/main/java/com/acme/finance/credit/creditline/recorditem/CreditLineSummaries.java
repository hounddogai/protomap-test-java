package com.acme.finance.credit.creditline.recorditem;

public final class CreditLineSummaries {
    private CreditLineSummaries() {}

    /** Starts a credit line summary in status proposed. */
    public static CreditLineSummary newCreditLineSummary(String code, String name) {
        return new CreditLineSummary(code, name, 0.0, "", 0.0, 0.0, CreditLineSummaryStatus.PROPOSED);
    }
}
