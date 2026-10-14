package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachAssignmentRules {
    private LimitBreachAssignmentRules() {}

    public static LimitBreachAssignmentValidator defaultLimitBreachAssignmentValidator() {
        return new LimitBreachAssignmentValidator(
                new ArrayList<>(List.of(
                        new LimitBreachAssignmentVisibleGuardRule(64),
                        new LimitBreachAssignmentFloorValueRangeRule(7.8, 676.0),
                        new LimitBreachAssignmentCodeLengthRule(255),
                        new LimitBreachAssignmentCurrencyLengthRule(255))));
    }
}
