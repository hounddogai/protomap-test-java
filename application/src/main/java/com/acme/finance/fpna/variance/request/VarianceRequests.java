package com.acme.finance.fpna.variance.request;

public final class VarianceRequests {
    private VarianceRequests() {}

    /** Starts a variance request in status proposed. */
    public static VarianceRequest newVarianceRequest(String code, String label) {
        return new VarianceRequest(code, label, "", 0.0, 0.0, 0.0, 0.0, "", "", "", VarianceRequestStatus.PROPOSED);
    }
}
