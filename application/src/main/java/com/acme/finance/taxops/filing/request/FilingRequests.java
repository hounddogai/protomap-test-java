package com.acme.finance.taxops.filing.request;

public final class FilingRequests {
    private FilingRequests() {}

    /** Starts a filing request in status created. */
    public static FilingRequest newFilingRequest(String code, String title) {
        return new FilingRequest(code, title, "", "", 0.0, "", 0.0, 0, 0, 0.0, 0.0, FilingRequestStatus.CREATED);
    }
}
