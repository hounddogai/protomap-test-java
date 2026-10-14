package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.ArrayList;
import java.util.List;

public final class TieredLimitBreachGroupRules {
    private TieredLimitBreachGroupRules() {}

    public static TieredLimitBreachGroupValidator defaultTieredLimitBreachGroupValidator() {
        return new TieredLimitBreachGroupValidator(
                new ArrayList<>(List.of(
                        new TieredLimitBreachGroupAllowedEntityCodeRule(new ArrayList<>(List.of("adaptive", "capped"))),
                        new TieredLimitBreachGroupRequiredLabelRule("tiered limit breach group needs a value"),
                        new TieredLimitBreachGroupAttemptsRangeRule(255, 3600),
                        new TieredLimitBreachGroupCountryLengthRule(120),
                        new TieredLimitBreachGroupThresholdRangeRule(9.5, 2157.1),
                        new TieredLimitBreachGroupRequiredCountryRule("tiered limit breach group needs an entry"))));
    }
}
