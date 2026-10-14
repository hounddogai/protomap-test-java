package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendRequestRules {
    private VendorSpendRequestRules() {}

    public static VendorSpendRequestValidator defaultVendorSpendRequestValidator() {
        return new VendorSpendRequestValidator(
                new ArrayList<>(List.of(
                        new VendorSpendRequestRequiredSummaryRule("vendor spend request needs this field"),
                        new VendorSpendRequestCodePrefixRule("X"),
                        new VendorSpendRequestNameLengthRule(80),
                        new VendorSpendRequestCodeLengthRule(3600),
                        new VendorSpendRequestEntityCodeLengthRule(86400),
                        new VendorSpendRequestRequiredEntityCodeRule("vendor spend request needs an entry"))));
    }
}
