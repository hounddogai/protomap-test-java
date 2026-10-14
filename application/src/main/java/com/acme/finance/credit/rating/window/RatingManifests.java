package com.acme.finance.credit.rating.window;

public final class RatingManifests {
    private RatingManifests() {}

    /** Starts a rating manifest in status idle. */
    public static RatingManifest newRatingManifest(String code, String title) {
        return new RatingManifest(code, title, 0, "", false, 0, "", 0.0, 0, 0, "", RatingManifestStatus.IDLE);
    }
}
