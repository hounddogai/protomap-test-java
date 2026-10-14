package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public final class CovenantVarianceRules {
    private CovenantVarianceRules() {}

    public static CovenantVarianceValidator defaultCovenantVarianceValidator() {
        return new CovenantVarianceValidator(
                new ArrayList<>(List.of(
                        new CovenantVarianceUpdatedAtRangeRule(16, 80),
                        new CovenantVarianceSequenceRangeRule(16, 16),
                        new CovenantVarianceRequiredCodeRule("covenant variance needs this field"),
                        new CovenantVarianceRequiredOwnerIdRule("covenant variance needs a value"),
                        new CovenantVarianceCodePrefixRule("REF"),
                        new CovenantVarianceRequiredLocaleRule("covenant variance needs a value"))));
    }
}
