package com.acme.finance.taxops.withholding.withholdingbundle;

public final class WithholdingExceptions {
    private WithholdingExceptions() {}

    /** Starts a withholding exception in status idle. */
    public static WithholdingException newWithholdingException(String code, String label) {
        return new WithholdingException(code, label, 0, 0.0, 0.0, 0.0, 0, "", 0.0, "", WithholdingExceptionStatus.IDLE);
    }
}
