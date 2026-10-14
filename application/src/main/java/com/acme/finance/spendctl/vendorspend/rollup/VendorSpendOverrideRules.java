package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendOverrideRules {
    private VendorSpendOverrideRules() {}

    public static VendorSpendOverrideValidator defaultVendorSpendOverrideValidator() {
        return new VendorSpendOverrideValidator(
                new ArrayList<>(List.of(
                        new VendorSpendOverrideNameLengthRule(86400),
                        new VendorSpendOverrideFloorValueRangeRule(6.9, 1282.5),
                        new VendorSpendOverrideRequiredSourceRule("vendor spend override needs an entry"),
                        new VendorSpendOverrideWeightRangeRule(2.9, 1270.2))));
    }
}
