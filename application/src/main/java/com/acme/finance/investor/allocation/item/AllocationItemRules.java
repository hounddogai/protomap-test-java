package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public final class AllocationItemRules {
    private AllocationItemRules() {}

    public static AllocationItemValidator defaultAllocationItemValidator() {
        return new AllocationItemValidator(
                new ArrayList<>(List.of(
                        new AllocationItemExternalRefLengthRule(80),
                        new AllocationItemTenorDaysRangeRule(80, 255),
                        new AllocationItemCodePrefixRule("OPS"),
                        new AllocationItemRequiredExternalRefRule("allocation item needs this field"),
                        new AllocationItemCodeLengthRule(86400))));
    }
}
