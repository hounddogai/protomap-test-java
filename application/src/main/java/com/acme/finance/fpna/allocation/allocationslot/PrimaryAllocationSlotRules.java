package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAllocationSlotRules {
    private PrimaryAllocationSlotRules() {}

    public static PrimaryAllocationSlotValidator defaultPrimaryAllocationSlotValidator() {
        return new PrimaryAllocationSlotValidator(
                new ArrayList<>(List.of(
                        new PrimaryAllocationSlotRequiredReviewerRule("primary allocation slot needs an entry"),
                        new PrimaryAllocationSlotCodePrefixRule("ACM"),
                        new PrimaryAllocationSlotRequiredEntityCodeRule("primary allocation slot needs an entry"))));
    }
}
