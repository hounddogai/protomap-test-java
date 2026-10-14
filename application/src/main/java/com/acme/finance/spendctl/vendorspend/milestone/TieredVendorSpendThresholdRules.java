package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public final class TieredVendorSpendThresholdRules {
    private TieredVendorSpendThresholdRules() {}

    public static TieredVendorSpendThresholdValidator defaultTieredVendorSpendThresholdValidator() {
        return new TieredVendorSpendThresholdValidator(
                new ArrayList<>(List.of(
                        new TieredVendorSpendThresholdRequiredNameRule("tiered vendor spend threshold needs a value"),
                        new TieredVendorSpendThresholdNameLengthRule(16),
                        new TieredVendorSpendThresholdApprovalLimitRangeRule(1.3, 973.3),
                        new TieredVendorSpendThresholdAllowedCodeRule(new ArrayList<>(List.of("global"))))));
    }
}
