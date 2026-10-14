package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;

public final class TieredWithholdingRules {
    private TieredWithholdingRules() {}

    /** Starts a tiered withholding rule in status new. */
    public static TieredWithholdingRule newTieredWithholdingRule(String code, String name) {
        return new TieredWithholdingRule(
                code,
                name,
                "",
                "",
                0.0,
                0,
                0.0,
                new ArrayList<>(),
                0.0,
                false,
                TieredWithholdingRuleStatus.NEW);
    }
}
