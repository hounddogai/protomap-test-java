package com.acme.finance.cashmgmt.cashposition.request;

public final class CashPositionRequests {
    private CashPositionRequests() {}

    /** Starts a cash position request in status requested. */
    public static CashPositionRequest newCashPositionRequest(String code, String title) {
        return new CashPositionRequest(code, title, "", "", 0, CashPositionRequestStatus.REQUESTED);
    }
}
