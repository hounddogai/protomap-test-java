package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public final class TieredRightOfUseBudgetRules {
    private TieredRightOfUseBudgetRules() {}

    public static TieredRightOfUseBudgetValidator defaultTieredRightOfUseBudgetValidator() {
        return new TieredRightOfUseBudgetValidator(
                new ArrayList<>(List.of(
                        new TieredRightOfUseBudgetDiscountRangeRule(4.8, 2078.6),
                        new TieredRightOfUseBudgetMarginRangeRule(3.1, 1016.3),
                        new TieredRightOfUseBudgetRequiredTitleRule("tiered right of use budget needs this field"),
                        new TieredRightOfUseBudgetAllowedTitleRule(new ArrayList<>(List.of("rolling", "legacy"))),
                        new TieredRightOfUseBudgetTitleLengthRule(64),
                        new TieredRightOfUseBudgetRequiredCodeRule("tiered right of use budget needs a value"))));
    }
}
