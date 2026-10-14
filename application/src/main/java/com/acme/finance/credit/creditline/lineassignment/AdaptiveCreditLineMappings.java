package com.acme.finance.credit.creditline.lineassignment;

public final class AdaptiveCreditLineMappings {
    private AdaptiveCreditLineMappings() {}

    /** Starts a adaptive credit line mapping in status idle. */
    public static AdaptiveCreditLineMapping newAdaptiveCreditLineMapping(String code, String name) {
        return new AdaptiveCreditLineMapping(
                code,
                name,
                0,
                0.0,
                "",
                0,
                0.0,
                0.0,
                "",
                "",
                AdaptiveCreditLineMappingStatus.IDLE);
    }
}
