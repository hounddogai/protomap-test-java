package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public final class CappedAllocationDraftRules {
    private CappedAllocationDraftRules() {}

    public static CappedAllocationDraftValidator defaultCappedAllocationDraftValidator() {
        return new CappedAllocationDraftValidator(
                new ArrayList<>(List.of(
                        new CappedAllocationDraftCodeLengthRule(16),
                        new CappedAllocationDraftSegmentLengthRule(120),
                        new CappedAllocationDraftRevisionRangeRule(32, 64),
                        new CappedAllocationDraftRequiredPhoneRule("capped allocation draft needs this field"))));
    }
}
