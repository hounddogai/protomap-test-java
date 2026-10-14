package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryVendorSpendMilestoneRules {
    private PrimaryVendorSpendMilestoneRules() {}

    public static PrimaryVendorSpendMilestoneValidator defaultPrimaryVendorSpendMilestoneValidator() {
        return new PrimaryVendorSpendMilestoneValidator(
                new ArrayList<>(List.of(
                        new PrimaryVendorSpendMilestoneTitleLengthRule(255),
                        new PrimaryVendorSpendMilestoneLabelLengthRule(120),
                        new PrimaryVendorSpendMilestoneTimezoneLengthRule(1000),
                        new PrimaryVendorSpendMilestoneRequiredTimezoneRule("primary vendor spend milestone needs this field"),
                        new PrimaryVendorSpendMilestoneCodeLengthRule(120))));
    }
}
