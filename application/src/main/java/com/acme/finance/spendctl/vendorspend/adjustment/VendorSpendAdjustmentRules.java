package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendAdjustmentRules {
    private VendorSpendAdjustmentRules() {}

    public static VendorSpendAdjustmentValidator defaultVendorSpendAdjustmentValidator() {
        return new VendorSpendAdjustmentValidator(
                new ArrayList<>(List.of(
                        new VendorSpendAdjustmentCodeLengthRule(80),
                        new VendorSpendAdjustmentTitleLengthRule(1000),
                        new VendorSpendAdjustmentCodePrefixRule("X"),
                        new VendorSpendAdjustmentPriorityRangeRule(16, 86400))));
    }
}
