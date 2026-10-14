package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendProfileRules {
    private VendorSpendProfileRules() {}

    public static VendorSpendProfileValidator defaultVendorSpendProfileValidator() {
        return new VendorSpendProfileValidator(
                new ArrayList<>(List.of(
                        new VendorSpendProfileRequiredCurrencyRule("vendor spend profile needs this field"),
                        new VendorSpendProfileExposureRangeRule(6.3, 764.8),
                        new VendorSpendProfileCodePrefixRule("ACM"))));
    }
}
