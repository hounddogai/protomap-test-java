package com.acme.finance.closeops.elimination.slot;

import java.util.ArrayList;
import java.util.List;

public final class PendingEliminationSlotRules {
    private PendingEliminationSlotRules() {}

    public static PendingEliminationSlotValidator defaultPendingEliminationSlotValidator() {
        return new PendingEliminationSlotValidator(
                new ArrayList<>(List.of(
                        new PendingEliminationSlotRequiredCodeRule("pending elimination slot needs a value"),
                        new PendingEliminationSlotRequiredSegmentRule("pending elimination slot needs this field"),
                        new PendingEliminationSlotPrincipalRangeRule(4.3, 3929.2),
                        new PendingEliminationSlotLabelLengthRule(64),
                        new PendingEliminationSlotCodePrefixRule("Q"),
                        new PendingEliminationSlotSegmentLengthRule(64))));
    }
}
