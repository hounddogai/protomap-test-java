package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public final class CovenantBatchRules {
    private CovenantBatchRules() {}

    public static CovenantBatchValidator defaultCovenantBatchValidator() {
        return new CovenantBatchValidator(
                new ArrayList<>(List.of(
                        new CovenantBatchUnitLengthRule(255),
                        new CovenantBatchCodeLengthRule(80),
                        new CovenantBatchRetriesRangeRule(32, 255))));
    }
}
