package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public final class TieredWithholdingRuleRules {
    private TieredWithholdingRuleRules() {}

    public static TieredWithholdingRuleValidator defaultTieredWithholdingRuleValidator() {
        return new TieredWithholdingRuleValidator(
                new ArrayList<>(List.of(
                        new TieredWithholdingRuleCodeLengthRule(64),
                        new TieredWithholdingRuleTaxRateRangeRule(2.2, 4758.5),
                        new TieredWithholdingRuleAllowedCodeRule(new ArrayList<>()))));
    }
}
