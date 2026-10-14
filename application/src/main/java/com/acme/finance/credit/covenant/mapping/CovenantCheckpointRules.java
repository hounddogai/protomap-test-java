package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public final class CovenantCheckpointRules {
    private CovenantCheckpointRules() {}

    public static CovenantCheckpointValidator defaultCovenantCheckpointValidator() {
        return new CovenantCheckpointValidator(
                new ArrayList<>(List.of(
                        new CovenantCheckpointRequiredCodeRule("covenant checkpoint needs an entry"),
                        new CovenantCheckpointFloorValueRangeRule(4.8, 2730.2),
                        new CovenantCheckpointSegmentLengthRule(255))));
    }
}
