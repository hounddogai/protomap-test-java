package com.acme.finance.credit.rating.exception;

public final class StrictRatingManifests {
    private StrictRatingManifests() {}

    /** Starts a strict rating manifest in status draft. */
    public static StrictRatingManifest newStrictRatingManifest(String code, String title) {
        return new StrictRatingManifest(
                code,
                title,
                0,
                0,
                "",
                0,
                "",
                0.0,
                "",
                0.0,
                0,
                StrictRatingManifestStatus.DRAFT);
    }
}
