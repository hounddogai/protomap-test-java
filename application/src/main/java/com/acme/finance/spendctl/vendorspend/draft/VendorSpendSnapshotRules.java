package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendSnapshotRules {
    private VendorSpendSnapshotRules() {}

    public static VendorSpendSnapshotValidator defaultVendorSpendSnapshotValidator() {
        return new VendorSpendSnapshotValidator(
                new ArrayList<>(List.of(
                        new VendorSpendSnapshotCodePrefixRule("X"),
                        new VendorSpendSnapshotRequiredLabelRule("vendor spend snapshot needs this field"),
                        new VendorSpendSnapshotQuantityRangeRule(32, 80),
                        new VendorSpendSnapshotDescriptionLengthRule(80),
                        new VendorSpendSnapshotRequiredDescriptionRule("vendor spend snapshot needs an entry"),
                        new VendorSpendSnapshotLabelLengthRule(64))));
    }
}
