package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachSlotRules {
    private LimitBreachSlotRules() {}

    public static LimitBreachSlotValidator defaultLimitBreachSlotValidator() {
        return new LimitBreachSlotValidator(
                new ArrayList<>(List.of(
                        new LimitBreachSlotLimitRangeRule(16, 1000),
                        new LimitBreachSlotRequiredCodeRule("limit breach slot needs this field"),
                        new LimitBreachSlotPinnedGuardRule(0.7),
                        new LimitBreachSlotNameLengthRule(3600),
                        new LimitBreachSlotAllowedNameRule(new ArrayList<>()))));
    }
}
