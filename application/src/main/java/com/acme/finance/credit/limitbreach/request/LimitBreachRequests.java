package com.acme.finance.credit.limitbreach.request;

public final class LimitBreachRequests {
    private LimitBreachRequests() {}

    /** Starts a limit breach request in status requested. */
    public static LimitBreachRequest newLimitBreachRequest(String code, String label) {
        return new LimitBreachRequest(code, label, "", "", "", 0.0, LimitBreachRequestStatus.REQUESTED);
    }
}
