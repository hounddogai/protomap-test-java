package com.acme.finance.closeops.elimination.rule;

public final class SeasonalEliminationRules {
    private SeasonalEliminationRules() {}

    /** Starts a seasonal elimination rule in status new. */
    public static SeasonalEliminationRule newSeasonalEliminationRule(String code, String title) {
        return new SeasonalEliminationRule(code, title, 0.0, "", "", 0, SeasonalEliminationRuleStatus.NEW);
    }
}
