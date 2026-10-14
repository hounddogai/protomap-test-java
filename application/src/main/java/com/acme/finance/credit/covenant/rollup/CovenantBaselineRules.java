package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public final class CovenantBaselineRules {
    private CovenantBaselineRules() {}

    public static CovenantBaselineValidator defaultCovenantBaselineValidator() {
        return new CovenantBaselineValidator(
                new ArrayList<>(List.of(
                        new CovenantBaselineRequiredNameRule("covenant baseline needs an entry"),
                        new CovenantBaselineAmountRangeRule(9.9, 4470.8),
                        new CovenantBaselineNameLengthRule(3600),
                        new CovenantBaselineCodeLengthRule(1000),
                        new CovenantBaselineMinimumRangeRule(8.8, 3406.5))));
    }
}
