package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendExceptionRules {
    private VendorSpendExceptionRules() {}

    public static VendorSpendExceptionValidator defaultVendorSpendExceptionValidator() {
        return new VendorSpendExceptionValidator(
                new ArrayList<>(List.of(
                        new VendorSpendExceptionRequiredCodeRule("vendor spend exception needs an entry"),
                        new VendorSpendExceptionAllowedSummaryRule(new ArrayList<>(List.of("legacy", "batched"))),
                        new VendorSpendExceptionNameLengthRule(1000),
                        new VendorSpendExceptionRequiredCostCenterRule("vendor spend exception needs an entry"))));
    }
}
