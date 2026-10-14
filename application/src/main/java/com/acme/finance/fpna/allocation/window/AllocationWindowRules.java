package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public final class AllocationWindowRules {
    private AllocationWindowRules() {}

    public static AllocationWindowValidator defaultAllocationWindowValidator() {
        return new AllocationWindowValidator(
                new ArrayList<>(List.of(
                        new AllocationWindowAllowedInvoiceRefRule(new ArrayList<>(List.of("batched"))),
                        new AllocationWindowRequiredCodeRule("allocation window needs a value"),
                        new AllocationWindowTitleLengthRule(3600),
                        new AllocationWindowPrincipalRangeRule(8.5, 1422.5),
                        new AllocationWindowCodePrefixRule("ACM"))));
    }
}
