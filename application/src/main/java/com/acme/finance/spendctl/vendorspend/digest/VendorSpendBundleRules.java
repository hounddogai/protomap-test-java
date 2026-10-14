package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendBundleRules {
    private VendorSpendBundleRules() {}

    public static VendorSpendBundleValidator defaultVendorSpendBundleValidator() {
        return new VendorSpendBundleValidator(
                new ArrayList<>(List.of(
                        new VendorSpendBundleCodePrefixRule("OPS"),
                        new VendorSpendBundleAmountRangeRule(9.2, 4452.2),
                        new VendorSpendBundleNameLengthRule(80),
                        new VendorSpendBundleRequiredNameRule("vendor spend bundle needs a value"))));
    }
}
