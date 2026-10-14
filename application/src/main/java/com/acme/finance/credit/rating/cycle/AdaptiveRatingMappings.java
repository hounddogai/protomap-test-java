package com.acme.finance.credit.rating.cycle;

public final class AdaptiveRatingMappings {
    private AdaptiveRatingMappings() {}

    /** Starts a adaptive rating mapping in status idle. */
    public static AdaptiveRatingMapping newAdaptiveRatingMapping(String code, String name) {
        return new AdaptiveRatingMapping(code, name, "", 0.0, 0, 0, 0.0, AdaptiveRatingMappingStatus.IDLE);
    }
}
