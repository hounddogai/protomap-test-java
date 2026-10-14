package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitSlotRules {
    private SpendLimitSlotRules() {}

    public static SpendLimitSlotValidator defaultSpendLimitSlotValidator() {
        return new SpendLimitSlotValidator(
                new ArrayList<>(List.of(
                        new SpendLimitSlotLabelLengthRule(64),
                        new SpendLimitSlotCreatedAtRangeRule(255, 1000),
                        new SpendLimitSlotRequiredCodeRule("spend limit slot needs an entry"),
                        new SpendLimitSlotCodeLengthRule(86400))));
    }
}
