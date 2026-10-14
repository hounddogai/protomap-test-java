package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.List;

public final class PendingPlanVersionItemRules {
    private PendingPlanVersionItemRules() {}

    public static PendingPlanVersionItemValidator defaultPendingPlanVersionItemValidator() {
        return new PendingPlanVersionItemValidator(
                new ArrayList<>(List.of(
                        new PendingPlanVersionItemRequiredCodeRule("pending plan version item needs a value"),
                        new PendingPlanVersionItemRequiredLedgerCodeRule("pending plan version item needs this field"),
                        new PendingPlanVersionItemUpdatedAtRangeRule(80, 3600))));
    }
}
