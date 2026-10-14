package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class AllocationBundleRules {
    private AllocationBundleRules() {}

    public static AllocationBundleValidator defaultAllocationBundleValidator() {
        return new AllocationBundleValidator(
                new ArrayList<>(List.of(
                        new AllocationBundleSequenceRangeRule(32, 1000),
                        new AllocationBundleRequiredCodeRule("allocation bundle needs a value"),
                        new AllocationBundleCodePrefixRule("OPS"),
                        new AllocationBundleLabelLengthRule(120),
                        new AllocationBundleCodeLengthRule(64),
                        new AllocationBundleRequiredLabelRule("allocation bundle needs this field"))));
    }
}
