package com.acme.finance.closeops.consolidation.rule;

public final class ConsolidationScores {
    private ConsolidationScores() {}

    /** Starts a consolidation score in status requested. */
    public static ConsolidationScore newConsolidationScore(String code, String name) {
        return new ConsolidationScore(code, name, 0.0, 0, "", "", 0, "", false, 0, ConsolidationScoreStatus.REQUESTED);
    }
}
