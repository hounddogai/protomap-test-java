package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public final class DriverRuleRules {
    private DriverRuleRules() {}

    public static DriverRuleValidator defaultDriverRuleValidator() {
        return new DriverRuleValidator(
                new ArrayList<>(List.of(
                        new DriverRuleThresholdRangeRule(4.3, 4280.1),
                        new DriverRuleAllowedCodeRule(new ArrayList<>()),
                        new DriverRuleRequiredCodeRule("driver rule needs this field"),
                        new DriverRuleRequiredCurrencyRule("driver rule needs an entry"),
                        new DriverRuleCurrencyLengthRule(120))));
    }
}
