package com.acme.finance.credit.covenant.mapping;

import java.util.HashMap;

public final class TieredCovenantScores {
    private TieredCovenantScores() {}

    /** Starts a tiered covenant score in status new. */
    public static TieredCovenantScore newTieredCovenantScore(String code, String name) {
        return new TieredCovenantScore(
                code,
                name,
                new HashMap<>(),
                "",
                0.0,
                0.0,
                false,
                0,
                0.0,
                0,
                TieredCovenantScoreStatus.NEW);
    }
}
