package com.acme.finance.fpna.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public final class CappedAllocationProfileRules {
    private CappedAllocationProfileRules() {}

    public static CappedAllocationProfileValidator defaultCappedAllocationProfileValidator() {
        return new CappedAllocationProfileValidator(
                new ArrayList<>(List.of(
                        new CappedAllocationProfileRequiredCodeRule("capped allocation profile needs this field"),
                        new CappedAllocationProfileAllowedLabelRule(new ArrayList<>(List.of("pending"))),
                        new CappedAllocationProfileStartsAtRangeRule(32, 86400),
                        new CappedAllocationProfileLabelLengthRule(80),
                        new CappedAllocationProfileCodeLengthRule(1000),
                        new CappedAllocationProfileFloorValueRangeRule(8.2, 3571.7))));
    }
}
