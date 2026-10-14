package com.acme.finance.credit.creditline.checkpoint;

public final class CreditLineExceptions {
    private CreditLineExceptions() {}

    /** Starts a credit line exception in status idle. */
    public static CreditLineException newCreditLineException(String code, String title) {
        return new CreditLineException(
                code,
                title,
                0.0,
                0,
                false,
                0.0,
                0,
                0,
                false,
                0.0,
                "",
                CreditLineExceptionStatus.IDLE);
    }
}
