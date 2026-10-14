package com.acme.finance.credit.creditline.target;

public final class CreditLineRequests {
    private CreditLineRequests() {}

    /** Starts a credit line request in status requested. */
    public static CreditLineRequest newCreditLineRequest(String code, String title) {
        return new CreditLineRequest(code, title, false, 0, 0, 0.0, CreditLineRequestStatus.REQUESTED);
    }
}
