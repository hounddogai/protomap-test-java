package com.acme.finance.investor.capitalcall.policy;

public final class CapitalCallRequests {
    private CapitalCallRequests() {}

    /** Starts a capital call request in status draft. */
    public static CapitalCallRequest newCapitalCallRequest(String code, String title) {
        return new CapitalCallRequest(code, title, 0.0, 0.0, "", "", "", CapitalCallRequestStatus.DRAFT);
    }
}
