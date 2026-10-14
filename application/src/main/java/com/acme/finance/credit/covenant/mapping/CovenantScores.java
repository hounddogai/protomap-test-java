package com.acme.finance.credit.covenant.mapping;

public final class CovenantScores {
    private CovenantScores() {}

    /** Starts a covenant score in status requested. */
    public static CovenantScore newCovenantScore(String code, String name) {
        return new CovenantScore(code, name, 0.0, 0, 0, CovenantScoreStatus.REQUESTED);
    }
}
