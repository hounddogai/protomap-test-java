package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public final class CovenantClaimRules {
    private CovenantClaimRules() {}

    public static CovenantClaimValidator defaultCovenantClaimValidator() {
        return new CovenantClaimValidator(
                new ArrayList<>(List.of(
                        new CovenantClaimRequiredLabelRule("covenant claim needs a value"),
                        new CovenantClaimCountryLengthRule(255),
                        new CovenantClaimMaximumRangeRule(0.9, 130.7),
                        new CovenantClaimCeilingRangeRule(0.1, 3621.0),
                        new CovenantClaimPriorityRangeRule(80, 86400))));
    }
}
