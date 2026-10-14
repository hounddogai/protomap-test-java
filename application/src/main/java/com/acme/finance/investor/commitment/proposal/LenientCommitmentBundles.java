package com.acme.finance.investor.commitment.proposal;

public final class LenientCommitmentBundles {
    private LenientCommitmentBundles() {}

    /** Starts a lenient commitment bundle in status draft. */
    public static LenientCommitmentBundle newLenientCommitmentBundle(String code, String label) {
        return new LenientCommitmentBundle(code, label, 0, false, 0.0, 0, LenientCommitmentBundleStatus.DRAFT);
    }
}
