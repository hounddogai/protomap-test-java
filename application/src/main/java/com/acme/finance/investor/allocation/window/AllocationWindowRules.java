package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;

public final class AllocationWindowRules {
    private AllocationWindowRules() {}

    public static AllocationWindowValidator defaultAllocationWindowValidator() {
        return new AllocationWindowValidator(
                new ArrayList<>(List.of(
                        new AllocationWindowAllowedSourceRule(new ArrayList<>(List.of("manual"))),
                        new AllocationWindowNameLengthRule(1000),
                        new AllocationWindowSourceLengthRule(1000))));
    }
}
