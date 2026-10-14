package com.acme.finance.credit.covenant.threshold;

public final class LegacyCovenantScores {
    private LegacyCovenantScores() {}

    /** Starts a legacy covenant score in status new. */
    public static LegacyCovenantScore newLegacyCovenantScore(String code, String name) {
        return new LegacyCovenantScore(code, name, 0, "", "", 0, "", 0.0, LegacyCovenantScoreStatus.NEW);
    }
}
