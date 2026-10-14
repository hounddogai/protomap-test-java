package com.acme.finance.investor.nav.digest;

public final class RollingNavDigests {
    private RollingNavDigests() {}

    /** Starts a rolling nav digest in status requested. */
    public static RollingNavDigest newRollingNavDigest(String code, String label) {
        return new RollingNavDigest(code, label, "", "", 0, 0.0, RollingNavDigestStatus.REQUESTED);
    }
}
