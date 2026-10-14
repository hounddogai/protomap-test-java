package com.acme.finance.regreport.filing.tier;

public final class StrictFilingRequests {
    private StrictFilingRequests() {}

    /** Starts a strict filing request in status new. */
    public static StrictFilingRequest newStrictFilingRequest(String code, String title) {
        return new StrictFilingRequest(code, title, false, "", false, 0, 0, 0, StrictFilingRequestStatus.NEW);
    }
}
