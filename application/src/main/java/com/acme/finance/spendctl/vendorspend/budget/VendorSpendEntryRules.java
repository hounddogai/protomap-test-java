package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendEntryRules {
    private VendorSpendEntryRules() {}

    public static VendorSpendEntryValidator defaultVendorSpendEntryValidator() {
        return new VendorSpendEntryValidator(
                new ArrayList<>(List.of(
                        new VendorSpendEntryTimezoneLengthRule(64),
                        new VendorSpendEntryCostRangeRule(3.3, 267.2),
                        new VendorSpendEntryAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new VendorSpendEntryRevisionRangeRule(80, 1000))));
    }
}
