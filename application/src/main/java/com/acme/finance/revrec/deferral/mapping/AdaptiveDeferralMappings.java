package com.acme.finance.revrec.deferral.mapping;

public final class AdaptiveDeferralMappings {
    private AdaptiveDeferralMappings() {}

    /** Starts a adaptive deferral mapping in status requested. */
    public static AdaptiveDeferralMapping newAdaptiveDeferralMapping(String code, String name) {
        return new AdaptiveDeferralMapping(
                code,
                name,
                "",
                "",
                false,
                0.0,
                0.0,
                AdaptiveDeferralMappingStatus.REQUESTED);
    }
}
