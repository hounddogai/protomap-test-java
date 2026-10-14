package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationNoticeRules {
    private AllocationNoticeRules() {}

    public static AllocationNoticeValidator defaultAllocationNoticeValidator() {
        return new AllocationNoticeValidator(
                new ArrayList<>(List.of(
                        new AllocationNoticeAllowedUnitRule(new ArrayList<>(List.of("weighted", "tiered", "regional"))),
                        new AllocationNoticeRequiredUnitRule("allocation notice needs a value"),
                        new AllocationNoticeSourceLengthRule(3600),
                        new AllocationNoticeCodePrefixRule("Q"),
                        new AllocationNoticeCodeLengthRule(120))));
    }
}
