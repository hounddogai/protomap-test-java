package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public final class ManualVendorSpendThresholdRules {
    private ManualVendorSpendThresholdRules() {}

    public static ManualVendorSpendThresholdValidator defaultManualVendorSpendThresholdValidator() {
        return new ManualVendorSpendThresholdValidator(
                new ArrayList<>(List.of(
                        new ManualVendorSpendThresholdRequiredCodeRule("manual vendor spend threshold needs a value"),
                        new ManualVendorSpendThresholdOwnerIdLengthRule(64),
                        new ManualVendorSpendThresholdRequiredOwnerIdRule("manual vendor spend threshold needs this field"),
                        new ManualVendorSpendThresholdMinimumRangeRule(2.6, 3150.3),
                        new ManualVendorSpendThresholdNameLengthRule(80),
                        new ManualVendorSpendThresholdCostCenterLengthRule(255))));
    }
}
