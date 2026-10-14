package com.acme.finance.taxops.taxreturn.plan;

public final class ScheduledTaxReturnRequests {
    private ScheduledTaxReturnRequests() {}

    /** Starts a scheduled tax return request in status created. */
    public static ScheduledTaxReturnRequest newScheduledTaxReturnRequest(String code, String label) {
        return new ScheduledTaxReturnRequest(code, label, 0.0, false, 0, "", ScheduledTaxReturnRequestStatus.CREATED);
    }
}
