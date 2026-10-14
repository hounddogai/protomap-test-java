package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;

public final class AccrualAllocationRules {
    private AccrualAllocationRules() {}

    public static AccrualAllocationValidator defaultAccrualAllocationValidator() {
        return new AccrualAllocationValidator(
                new ArrayList<>(List.of(
                        new AccrualAllocationSegmentLengthRule(86400),
                        new AccrualAllocationApprovedGuardRule(80),
                        new AccrualAllocationSequenceRangeRule(255, 1000),
                        new AccrualAllocationBatchSizeRangeRule(64, 86400),
                        new AccrualAllocationCodeLengthRule(64))));
    }
}
