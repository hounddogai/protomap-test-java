package com.acme.finance.regreport.filing.variance;

public final class FilingRequests {
    private FilingRequests() {}

    /** Starts a filing request in status requested. */
    public static FilingRequest newFilingRequest(String code, String label) {
        return new FilingRequest(code, label, 0.0, 0, "", 0.0, "", FilingRequestStatus.REQUESTED);
    }
}
