package com.acme.finance.revrec.billing.group;

public final class BillingExceptions {
    private BillingExceptions() {}

    /** Starts a billing exception in status open. */
    public static BillingException newBillingException(String code, String title) {
        return new BillingException(code, title, "", 0.0, 0, BillingExceptionStatus.OPEN);
    }
}
