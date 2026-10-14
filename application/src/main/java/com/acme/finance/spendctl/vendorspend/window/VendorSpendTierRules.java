package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendTierRules {
    private VendorSpendTierRules() {}

    public static VendorSpendTierValidator defaultVendorSpendTierValidator() {
        return new VendorSpendTierValidator(
                new ArrayList<>(List.of(
                        new VendorSpendTierCodePrefixRule("ACM"),
                        new VendorSpendTierNameLengthRule(86400),
                        new VendorSpendTierWindowDaysRangeRule(120, 3600))));
    }
}
