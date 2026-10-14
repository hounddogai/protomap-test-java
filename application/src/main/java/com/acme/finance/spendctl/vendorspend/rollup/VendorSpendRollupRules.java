package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendRollupRules {
    private VendorSpendRollupRules() {}

    public static VendorSpendRollupValidator defaultVendorSpendRollupValidator() {
        return new VendorSpendRollupValidator(
                new ArrayList<>(List.of(
                        new VendorSpendRollupTitleLengthRule(3600),
                        new VendorSpendRollupCapacityRangeRule(120, 1000),
                        new VendorSpendRollupWindowDaysRangeRule(16, 120),
                        new VendorSpendRollupCodeLengthRule(1000))));
    }
}
