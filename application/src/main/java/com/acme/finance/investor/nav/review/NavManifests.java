package com.acme.finance.investor.nav.review;

public final class NavManifests {
    private NavManifests() {}

    /** Starts a nav manifest in status idle. */
    public static NavManifest newNavManifest(String code, String title) {
        return new NavManifest(code, title, 0, 0, "", "", 0.0, NavManifestStatus.IDLE);
    }
}
