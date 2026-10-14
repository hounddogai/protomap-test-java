package com.acme.finance.regreport.validation.reservation;

public final class AdaptiveValidationRollups {
    private AdaptiveValidationRollups() {}

    /** Starts a adaptive validation rollup in status new. */
    public static AdaptiveValidationRollup newAdaptiveValidationRollup(String code, String label) {
        return new AdaptiveValidationRollup(
                code,
                label,
                "",
                false,
                0,
                0.0,
                0.0,
                "",
                "",
                0.0,
                AdaptiveValidationRollupStatus.NEW);
    }
}
