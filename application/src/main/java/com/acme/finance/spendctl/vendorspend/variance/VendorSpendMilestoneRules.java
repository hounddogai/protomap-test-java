package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendMilestoneRules {
    private VendorSpendMilestoneRules() {}

    public static VendorSpendMilestoneValidator defaultVendorSpendMilestoneValidator() {
        return new VendorSpendMilestoneValidator(
                new ArrayList<>(List.of(
                        new VendorSpendMilestoneRequiredNameRule("vendor spend milestone needs this field"),
                        new VendorSpendMilestoneRequiredLabelRule("vendor spend milestone needs a value"),
                        new VendorSpendMilestoneDescriptionLengthRule(32),
                        new VendorSpendMilestoneRequiredDescriptionRule("vendor spend milestone needs a value"))));
    }
}
