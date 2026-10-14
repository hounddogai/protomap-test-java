package com.acme.finance.credit.limitbreach.baseline;

public final class PendingLimitBreachDigests {
    private PendingLimitBreachDigests() {}

    /** Starts a pending limit breach digest in status proposed. */
    public static PendingLimitBreachDigest newPendingLimitBreachDigest(String code, String label) {
        return new PendingLimitBreachDigest(
                code,
                label,
                0,
                "",
                "",
                0,
                0,
                0.0,
                "",
                0,
                PendingLimitBreachDigestStatus.PROPOSED);
    }
}
