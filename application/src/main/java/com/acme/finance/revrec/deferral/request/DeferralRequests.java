package com.acme.finance.revrec.deferral.request;

public final class DeferralRequests {
    private DeferralRequests() {}

    /** Starts a deferral request in status planned. */
    public static DeferralRequest newDeferralRequest(String code, String label) {
        return new DeferralRequest(code, label, 0.0, "", 0, 0, DeferralRequestStatus.PLANNED);
    }
}
