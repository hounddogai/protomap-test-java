package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public final class CovenantAdjustmentRules {
    private CovenantAdjustmentRules() {}

    public static CovenantAdjustmentValidator defaultCovenantAdjustmentValidator() {
        return new CovenantAdjustmentValidator(
                new ArrayList<>(List.of(
                        new CovenantAdjustmentAllowedNameRule(new ArrayList<>(List.of("tiered", "weighted"))),
                        new CovenantAdjustmentPrincipalRangeRule(9.3, 2145.2),
                        new CovenantAdjustmentMaximumRangeRule(4.1, 3290.6),
                        new CovenantAdjustmentChecksumLengthRule(32))));
    }
}
