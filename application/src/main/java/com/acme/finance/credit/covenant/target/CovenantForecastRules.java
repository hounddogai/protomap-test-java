package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public final class CovenantForecastRules {
    private CovenantForecastRules() {}

    public static CovenantForecastValidator defaultCovenantForecastValidator() {
        return new CovenantForecastValidator(
                new ArrayList<>(List.of(
                        new CovenantForecastFloorValueRangeRule(4.6, 2736.5),
                        new CovenantForecastSequenceRangeRule(120, 3600),
                        new CovenantForecastRequiredCodeRule("covenant forecast needs this field"),
                        new CovenantForecastCodeLengthRule(120))));
    }
}
