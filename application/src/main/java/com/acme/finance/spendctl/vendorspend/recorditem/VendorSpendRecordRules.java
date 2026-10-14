package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendRecordRules {
    private VendorSpendRecordRules() {}

    public static VendorSpendRecordValidator defaultVendorSpendRecordValidator() {
        return new VendorSpendRecordValidator(
                new ArrayList<>(List.of(
                        new VendorSpendRecordPinnedGuardRule(0.3),
                        new VendorSpendRecordTaxRateRangeRule(2.2, 4848.8),
                        new VendorSpendRecordRequiredTitleRule("vendor spend record needs this field"))));
    }
}
