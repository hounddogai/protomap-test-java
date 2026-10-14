package com.acme.finance.revrec.standaloneprice.rule;

public final class StandalonePriceRules {
    private StandalonePriceRules() {}

    /** Starts a standalone price rule in status draft. */
    public static StandalonePriceRule newStandalonePriceRule(String code, String title) {
        return new StandalonePriceRule(code, title, 0, 0, 0.0, "", StandalonePriceRuleStatus.DRAFT);
    }
}
