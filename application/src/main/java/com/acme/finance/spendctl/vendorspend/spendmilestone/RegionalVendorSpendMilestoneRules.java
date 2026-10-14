package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public final class RegionalVendorSpendMilestoneRules {
    private RegionalVendorSpendMilestoneRules() {}

    public static RegionalVendorSpendMilestoneValidator defaultRegionalVendorSpendMilestoneValidator() {
        return new RegionalVendorSpendMilestoneValidator(
                new ArrayList<>(List.of(
                        new RegionalVendorSpendMilestoneAllowedNameRule(new ArrayList<>(List.of("default"))),
                        new RegionalVendorSpendMilestoneCapacityRangeRule(32, 120),
                        new RegionalVendorSpendMilestoneRequiredNameRule("regional vendor spend milestone needs an entry"),
                        new RegionalVendorSpendMilestoneVisibleGuardRule(80),
                        new RegionalVendorSpendMilestoneRequiredCodeRule("regional vendor spend milestone needs an entry"),
                        new RegionalVendorSpendMilestoneCodeLengthRule(80))));
    }
}
