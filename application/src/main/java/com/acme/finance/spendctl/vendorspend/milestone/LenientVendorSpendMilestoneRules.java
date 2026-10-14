package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public final class LenientVendorSpendMilestoneRules {
    private LenientVendorSpendMilestoneRules() {}

    public static LenientVendorSpendMilestoneValidator defaultLenientVendorSpendMilestoneValidator() {
        return new LenientVendorSpendMilestoneValidator(
                new ArrayList<>(List.of(
                        new LenientVendorSpendMilestoneAllowedUnitRule(new ArrayList<>()),
                        new LenientVendorSpendMilestoneRequiredUnitRule("lenient vendor spend milestone needs this field"),
                        new LenientVendorSpendMilestoneUnitLengthRule(16),
                        new LenientVendorSpendMilestoneRequiredCodeRule("lenient vendor spend milestone needs an entry"))));
    }
}
