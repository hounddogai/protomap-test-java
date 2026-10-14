package com.acme.finance.investor.nav.navdigest;

public final class StrictNavDigests {
    private StrictNavDigests() {}

    /** Starts a strict nav digest in status new. */
    public static StrictNavDigest newStrictNavDigest(String code, String label) {
        return new StrictNavDigest(code, label, "", "", 0, 0.0, "", 0.0, StrictNavDigestStatus.NEW);
    }
}
