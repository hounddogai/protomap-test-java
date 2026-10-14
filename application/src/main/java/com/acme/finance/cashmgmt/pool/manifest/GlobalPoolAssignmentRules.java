package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPoolAssignmentRules {
    private GlobalPoolAssignmentRules() {}

    public static GlobalPoolAssignmentValidator defaultGlobalPoolAssignmentValidator() {
        return new GlobalPoolAssignmentValidator(
                new ArrayList<>(List.of(
                        new GlobalPoolAssignmentWeightRangeRule(1.9, 4827.1),
                        new GlobalPoolAssignmentCodeLengthRule(64),
                        new GlobalPoolAssignmentCurrencyLengthRule(86400))));
    }
}
