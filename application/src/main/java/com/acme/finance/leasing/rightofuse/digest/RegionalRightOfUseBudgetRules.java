package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public final class RegionalRightOfUseBudgetRules {
    private RegionalRightOfUseBudgetRules() {}

    public static RegionalRightOfUseBudgetValidator defaultRegionalRightOfUseBudgetValidator() {
        return new RegionalRightOfUseBudgetValidator(
                new ArrayList<>(List.of(
                        new RegionalRightOfUseBudgetRequiredCodeRule("regional right of use budget needs this field"),
                        new RegionalRightOfUseBudgetCostRangeRule(2.4, 4033.8),
                        new RegionalRightOfUseBudgetRequiredTitleRule("regional right of use budget needs a value"))));
    }
}
