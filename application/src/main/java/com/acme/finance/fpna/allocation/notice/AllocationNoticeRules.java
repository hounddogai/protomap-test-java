package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.List;

public final class AllocationNoticeRules {
    private AllocationNoticeRules() {}

    public static AllocationNoticeValidator defaultAllocationNoticeValidator() {
        return new AllocationNoticeValidator(
                new ArrayList<>(List.of(
                        new AllocationNoticeRequiredCounterpartyRule("allocation notice needs a value"),
                        new AllocationNoticeRequiredSegmentRule("allocation notice needs a value"),
                        new AllocationNoticeTitleLengthRule(120),
                        new AllocationNoticeSegmentLengthRule(3600))));
    }
}
