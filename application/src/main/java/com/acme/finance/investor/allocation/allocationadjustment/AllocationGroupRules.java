package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;

public final class AllocationGroupRules {
    private AllocationGroupRules() {}

    public static AllocationGroupValidator defaultAllocationGroupValidator() {
        return new AllocationGroupValidator(
                new ArrayList<>(List.of(
                        new AllocationGroupRequiredLabelRule("allocation group needs an entry"),
                        new AllocationGroupRequiredInvoiceRefRule("allocation group needs a value"),
                        new AllocationGroupCodePrefixRule("ACM"),
                        new AllocationGroupDiscountRangeRule(7.6, 4147.6),
                        new AllocationGroupRequiredCodeRule("allocation group needs a value"),
                        new AllocationGroupAllowedInvoiceRefRule(new ArrayList<>(List.of("tiered", "strict"))))));
    }
}
