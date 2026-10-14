package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public final class PrimarySweepRuleRules {
    private PrimarySweepRuleRules() {}

    public static PrimarySweepRuleValidator defaultPrimarySweepRuleValidator() {
        return new PrimarySweepRuleValidator(
                new ArrayList<>(List.of(
                        new PrimarySweepRuleRequiredSourceRule("primary sweep rule needs a value"),
                        new PrimarySweepRuleDescriptionLengthRule(32),
                        new PrimarySweepRuleCodeLengthRule(80),
                        new PrimarySweepRuleRequiredCodeRule("primary sweep rule needs an entry"),
                        new PrimarySweepRuleSourceLengthRule(32),
                        new PrimarySweepRuleFloorValueRangeRule(2.3, 620.9))));
    }
}
