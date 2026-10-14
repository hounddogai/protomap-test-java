package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendGroupRules {
    private VendorSpendGroupRules() {}

    public static VendorSpendGroupValidator defaultVendorSpendGroupValidator() {
        return new VendorSpendGroupValidator(
                new ArrayList<>(List.of(
                        new VendorSpendGroupCodeLengthRule(3600),
                        new VendorSpendGroupRequiredDescriptionRule("vendor spend group needs an entry"),
                        new VendorSpendGroupCodePrefixRule("X"),
                        new VendorSpendGroupTitleLengthRule(16))));
    }
}
