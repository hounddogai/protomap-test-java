package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;

public final class FallbackDeferralRollups {
    private FallbackDeferralRollups() {}

    /** Starts a fallback deferral rollup in status idle. */
    public static FallbackDeferralRollup newFallbackDeferralRollup(String code, String title) {
        return new FallbackDeferralRollup(
                code,
                title,
                0.0,
                "",
                new ArrayList<>(),
                0.0,
                "",
                false,
                0,
                0.0,
                "",
                FallbackDeferralRollupStatus.IDLE);
    }
}
