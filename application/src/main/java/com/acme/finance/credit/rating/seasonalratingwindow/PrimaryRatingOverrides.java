package com.acme.finance.credit.rating.seasonalratingwindow;

public final class PrimaryRatingOverrides {
    private PrimaryRatingOverrides() {}

    /** Starts a primary rating override in status requested. */
    public static PrimaryRatingOverride newPrimaryRatingOverride(String code, String name) {
        return new PrimaryRatingOverride(
                code,
                name,
                "",
                0,
                0,
                "",
                "",
                0,
                0.0,
                "",
                false,
                PrimaryRatingOverrideStatus.REQUESTED);
    }
}
