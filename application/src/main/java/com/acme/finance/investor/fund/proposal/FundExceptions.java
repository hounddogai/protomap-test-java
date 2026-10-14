package com.acme.finance.investor.fund.proposal;

public final class FundExceptions {
    private FundExceptions() {}

    /** Starts a fund exception in status created. */
    public static FundException newFundException(String code, String label) {
        return new FundException(code, label, false, 0, "", 0.0, FundExceptionStatus.CREATED);
    }
}
