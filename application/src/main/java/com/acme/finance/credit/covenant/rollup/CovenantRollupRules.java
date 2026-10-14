package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public final class CovenantRollupRules {
    private CovenantRollupRules() {}

    public static CovenantRollupValidator defaultCovenantRollupValidator() {
        return new CovenantRollupValidator(
                new ArrayList<>(List.of(
                        new CovenantRollupRequiredPhoneRule("covenant rollup needs an entry"),
                        new CovenantRollupAllowedNameRule(new ArrayList<>(List.of("regional", "rolling", "rolling"))),
                        new CovenantRollupInterestRateRangeRule(7.2, 1634.2),
                        new CovenantRollupCurrencyLengthRule(64))));
    }
}
