package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAllocationProfileRules {
    private RegionalAllocationProfileRules() {}

    public static RegionalAllocationProfileValidator defaultRegionalAllocationProfileValidator() {
        return new RegionalAllocationProfileValidator(
                new ArrayList<>(List.of(
                        new RegionalAllocationProfileAllowedNameRule(new ArrayList<>(List.of("fallback", "tiered", "manual"))),
                        new RegionalAllocationProfileRequiredNameRule("regional allocation profile needs a value"),
                        new RegionalAllocationProfileNameLengthRule(80))));
    }
}
