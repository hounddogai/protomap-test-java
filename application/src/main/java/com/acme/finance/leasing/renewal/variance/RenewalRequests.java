package com.acme.finance.leasing.renewal.variance;

public final class RenewalRequests {
    private RenewalRequests() {}

    /** Starts a renewal request in status new. */
    public static RenewalRequest newRenewalRequest(String code, String name) {
        return new RenewalRequest(code, name, 0, 0.0, 0, "", "", "", RenewalRequestStatus.NEW);
    }
}
