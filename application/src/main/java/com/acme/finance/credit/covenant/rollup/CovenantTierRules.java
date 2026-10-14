package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public final class CovenantTierRules {
    private CovenantTierRules() {}

    public static CovenantTierValidator defaultCovenantTierValidator() {
        return new CovenantTierValidator(
                new ArrayList<>(List.of(
                        new CovenantTierLabelLengthRule(86400),
                        new CovenantTierCeilingRangeRule(3.9, 2809.8),
                        new CovenantTierCodeLengthRule(3600),
                        new CovenantTierRequiredLabelRule("covenant tier needs a value"),
                        new CovenantTierRequiredNotesRule("covenant tier needs an entry"),
                        new CovenantTierUpdatedAtRangeRule(32, 3600))));
    }
}
