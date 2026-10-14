package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.List;

public final class CovenantExceptionRules {
    private CovenantExceptionRules() {}

    public static CovenantExceptionValidator defaultCovenantExceptionValidator() {
        return new CovenantExceptionValidator(
                new ArrayList<>(List.of(
                        new CovenantExceptionTitleLengthRule(120),
                        new CovenantExceptionCurrencyLengthRule(64),
                        new CovenantExceptionRequiredTitleRule("covenant exception needs a value"),
                        new CovenantExceptionTenorDaysRangeRule(64, 80))));
    }
}
