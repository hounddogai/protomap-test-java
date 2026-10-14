package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAllocationProfileRules {
    private PrimaryAllocationProfileRules() {}

    public static PrimaryAllocationProfileValidator defaultPrimaryAllocationProfileValidator() {
        return new PrimaryAllocationProfileValidator(
                new ArrayList<>(List.of(
                        new PrimaryAllocationProfileGraceDaysRangeRule(16, 32),
                        new PrimaryAllocationProfileRequiredCodeRule("primary allocation profile needs an entry"),
                        new PrimaryAllocationProfileAllowedCodeRule(new ArrayList<>(List.of("pending", "legacy"))),
                        new PrimaryAllocationProfileTitleLengthRule(32),
                        new PrimaryAllocationProfileLabelLengthRule(120))));
    }
}
