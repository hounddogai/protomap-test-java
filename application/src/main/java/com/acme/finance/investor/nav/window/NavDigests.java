package com.acme.finance.investor.nav.window;

public final class NavDigests {
    private NavDigests() {}

    /** Starts a nav digest in status open. */
    public static NavDigest newNavDigest(String code, String title) {
        return new NavDigest(code, title, 0.0, "", 0.0, "", NavDigestStatus.OPEN);
    }
}
