package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class NavAllocationRules {
    private NavAllocationRules() {}

    public static NavAllocationValidator defaultNavAllocationValidator() {
        return new NavAllocationValidator(
                new ArrayList<>(List.of(
                        new NavAllocationRequiredCategoryRule("nav allocation needs a value"),
                        new NavAllocationLabelLengthRule(1000),
                        new NavAllocationCategoryLengthRule(120),
                        new NavAllocationPinnedGuardRule(6.0),
                        new NavAllocationCodeLengthRule(16),
                        new NavAllocationRequiredNotesRule("nav allocation needs this field"))));
    }
}
