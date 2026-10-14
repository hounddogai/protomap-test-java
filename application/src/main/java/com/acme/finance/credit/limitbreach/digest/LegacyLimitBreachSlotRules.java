package com.acme.finance.credit.limitbreach.digest;

import java.util.ArrayList;
import java.util.List;

public final class LegacyLimitBreachSlotRules {
    private LegacyLimitBreachSlotRules() {}

    public static LegacyLimitBreachSlotValidator defaultLegacyLimitBreachSlotValidator() {
        return new LegacyLimitBreachSlotValidator(
                new ArrayList<>(List.of(
                        new LegacyLimitBreachSlotSummaryLengthRule(16),
                        new LegacyLimitBreachSlotRequiredSummaryRule("legacy limit breach slot needs a value"),
                        new LegacyLimitBreachSlotCodePrefixRule("OPS"),
                        new LegacyLimitBreachSlotLocaleLengthRule(16),
                        new LegacyLimitBreachSlotRequiredCodeRule("legacy limit breach slot needs a value"))));
    }
}
