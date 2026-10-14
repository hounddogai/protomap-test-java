package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public final class CovenantRecordRules {
    private CovenantRecordRules() {}

    public static CovenantRecordValidator defaultCovenantRecordValidator() {
        return new CovenantRecordValidator(
                new ArrayList<>(List.of(
                        new CovenantRecordCodeLengthRule(1000),
                        new CovenantRecordRequiredCostCenterRule("covenant record needs an entry"),
                        new CovenantRecordAmountRangeRule(9.0, 817.0),
                        new CovenantRecordAllowedCostCenterRule(new ArrayList<>(List.of("batched"))),
                        new CovenantRecordChannelLengthRule(3600))));
    }
}
