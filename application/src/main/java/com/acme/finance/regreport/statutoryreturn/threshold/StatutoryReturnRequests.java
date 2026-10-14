package com.acme.finance.regreport.statutoryreturn.threshold;

public final class StatutoryReturnRequests {
    private StatutoryReturnRequests() {}

    /** Starts a statutory return request in status proposed. */
    public static StatutoryReturnRequest newStatutoryReturnRequest(String code, String label) {
        return new StatutoryReturnRequest(code, label, 0, 0, 0, 0.0, StatutoryReturnRequestStatus.PROPOSED);
    }
}
