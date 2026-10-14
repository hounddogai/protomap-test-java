package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public final class FallbackAllocationOverrideRules {
    private FallbackAllocationOverrideRules() {}

    public static FallbackAllocationOverrideValidator defaultFallbackAllocationOverrideValidator() {
        return new FallbackAllocationOverrideValidator(
                new ArrayList<>(List.of(
                        new FallbackAllocationOverrideCodePrefixRule("OPS"),
                        new FallbackAllocationOverrideOwnerIdLengthRule(120),
                        new FallbackAllocationOverrideQuantityRangeRule(32, 120),
                        new FallbackAllocationOverrideCodeLengthRule(16))));
    }
}
