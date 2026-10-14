package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public final class CappedAllocationThresholdRules {
    private CappedAllocationThresholdRules() {}

    public static CappedAllocationThresholdValidator defaultCappedAllocationThresholdValidator() {
        return new CappedAllocationThresholdValidator(
                new ArrayList<>(List.of(
                        new CappedAllocationThresholdCodePrefixRule("REF"),
                        new CappedAllocationThresholdRequiredCodeRule("capped allocation threshold needs a value"),
                        new CappedAllocationThresholdVisibleGuardRule(64),
                        new CappedAllocationThresholdRequiredNameRule("capped allocation threshold needs this field"),
                        new CappedAllocationThresholdCodeLengthRule(3600),
                        new CappedAllocationThresholdAttemptsRangeRule(16, 86400))));
    }
}
