package com.acme.finance.leasing.amortization.overrideitem;

public final class PendingAmortizationDigests {
    private PendingAmortizationDigests() {}

    /** Starts a pending amortization digest in status planned. */
    public static PendingAmortizationDigest newPendingAmortizationDigest(String code, String title) {
        return new PendingAmortizationDigest(
                code,
                title,
                0.0,
                0,
                false,
                "",
                "",
                0,
                "",
                PendingAmortizationDigestStatus.PLANNED);
    }
}
