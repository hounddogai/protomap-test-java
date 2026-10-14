package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CovenantCycleRules {
    private CovenantCycleRules() {}

    public static CovenantCycleValidator defaultCovenantCycleValidator() {
        return new CovenantCycleValidator(
                new ArrayList<>(List.of(
                        new CovenantCycleRequiredCurrencyRule("covenant cycle needs this field"),
                        new CovenantCycleRequiredCodeRule("covenant cycle needs this field"),
                        new CovenantCycleCurrencyLengthRule(80),
                        new CovenantCycleAllowedCurrencyRule(new ArrayList<>(List.of("tiered", "manual"))))));
    }
}
