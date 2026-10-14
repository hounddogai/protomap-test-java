package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CovenantThresholdRules {
    private CovenantThresholdRules() {}

    public static CovenantThresholdValidator defaultCovenantThresholdValidator() {
        return new CovenantThresholdValidator(
                new ArrayList<>(List.of(
                        new CovenantThresholdRequiredCodeRule("covenant threshold needs an entry"),
                        new CovenantThresholdLabelLengthRule(80),
                        new CovenantThresholdRequiredLabelRule("covenant threshold needs a value"),
                        new CovenantThresholdRegionLengthRule(32))));
    }
}
