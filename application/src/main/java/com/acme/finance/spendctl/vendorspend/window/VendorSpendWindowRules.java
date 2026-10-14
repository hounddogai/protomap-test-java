package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendWindowRules {
    private VendorSpendWindowRules() {}

    public static VendorSpendWindowValidator defaultVendorSpendWindowValidator() {
        return new VendorSpendWindowValidator(
                new ArrayList<>(List.of(
                        new VendorSpendWindowCodePrefixRule("REF"),
                        new VendorSpendWindowAllowedFiscalPeriodRule(
                                new ArrayList<>(List.of("batched", "regional", "weighted"))),
                        new VendorSpendWindowRequiredLabelRule("vendor spend window needs this field"),
                        new VendorSpendWindowRequiredCostCenterRule("vendor spend window needs an entry"),
                        new VendorSpendWindowCodeLengthRule(1000))));
    }
}
