package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachDraftRules {
    private LimitBreachDraftRules() {}

    public static LimitBreachDraftValidator defaultLimitBreachDraftValidator() {
        return new LimitBreachDraftValidator(
                new ArrayList<>(List.of(
                        new LimitBreachDraftExposureRangeRule(0.9, 164.7),
                        new LimitBreachDraftAllowedTitleRule(new ArrayList<>(List.of("scheduled", "adaptive"))),
                        new LimitBreachDraftRequiredDescriptionRule("limit breach draft needs an entry"),
                        new LimitBreachDraftCodeLengthRule(32))));
    }
}
