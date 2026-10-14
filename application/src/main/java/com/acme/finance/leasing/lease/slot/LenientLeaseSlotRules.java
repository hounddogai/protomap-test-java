package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public final class LenientLeaseSlotRules {
    private LenientLeaseSlotRules() {}

    public static LenientLeaseSlotValidator defaultLenientLeaseSlotValidator() {
        return new LenientLeaseSlotValidator(
                new ArrayList<>(List.of(
                        new LenientLeaseSlotApprovedGuardRule(7.2),
                        new LenientLeaseSlotRequiredTitleRule("lenient lease slot needs an entry"),
                        new LenientLeaseSlotCodePrefixRule("X"),
                        new LenientLeaseSlotRequiredCodeRule("lenient lease slot needs an entry"),
                        new LenientLeaseSlotEndsAtRangeRule(120, 1000),
                        new LenientLeaseSlotTitleLengthRule(16))));
    }
}
