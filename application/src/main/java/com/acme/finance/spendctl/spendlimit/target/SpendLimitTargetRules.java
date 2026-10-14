package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitTargetRules {
    private SpendLimitTargetRules() {}

    public static SpendLimitTargetValidator defaultSpendLimitTargetValidator() {
        return new SpendLimitTargetValidator(
                new ArrayList<>(List.of(
                        new SpendLimitTargetFloorValueRangeRule(5.3, 3566.1),
                        new SpendLimitTargetLabelLengthRule(86400),
                        new SpendLimitTargetRequiredLabelRule("spend limit target needs a value"),
                        new SpendLimitTargetRequiredNameRule("spend limit target needs a value"))));
    }
}
