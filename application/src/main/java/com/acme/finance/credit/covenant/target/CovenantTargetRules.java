package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public final class CovenantTargetRules {
    private CovenantTargetRules() {}

    public static CovenantTargetValidator defaultCovenantTargetValidator() {
        return new CovenantTargetValidator(
                new ArrayList<>(List.of(
                        new CovenantTargetAllowedRegionRule(new ArrayList<>()),
                        new CovenantTargetSequenceRangeRule(32, 1000),
                        new CovenantTargetCodePrefixRule("OPS"),
                        new CovenantTargetRequiredNameRule("covenant target needs an entry"),
                        new CovenantTargetCounterpartyLengthRule(120),
                        new CovenantTargetRequiredCodeRule("covenant target needs an entry"))));
    }
}
