package com.acme.finance.credit.limitbreach.group;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachGroupRules {
    private LimitBreachGroupRules() {}

    public static LimitBreachGroupValidator defaultLimitBreachGroupValidator() {
        return new LimitBreachGroupValidator(
                new ArrayList<>(List.of(
                        new LimitBreachGroupLabelLengthRule(255),
                        new LimitBreachGroupCodeLengthRule(120),
                        new LimitBreachGroupRevisionRangeRule(1000, 3600))));
    }
}
