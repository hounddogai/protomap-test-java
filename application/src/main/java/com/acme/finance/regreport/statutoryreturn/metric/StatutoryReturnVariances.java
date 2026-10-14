package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.HashMap;

public final class StatutoryReturnVariances {
    private StatutoryReturnVariances() {}

    /** Starts a statutory return variance in status idle. */
    public static StatutoryReturnVariance newStatutoryReturnVariance(String code, String label) {
        return new StatutoryReturnVariance(
                code,
                label,
                0.0,
                0,
                0,
                0.0,
                "",
                0.0,
                0.0,
                new HashMap<>(),
                0.0,
                StatutoryReturnVarianceStatus.IDLE);
    }
}
