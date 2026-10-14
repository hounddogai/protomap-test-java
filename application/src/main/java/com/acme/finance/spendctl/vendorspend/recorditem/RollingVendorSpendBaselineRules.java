package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class RollingVendorSpendBaselineRules {
    private RollingVendorSpendBaselineRules() {}

    public static RollingVendorSpendBaselineValidator defaultRollingVendorSpendBaselineValidator() {
        return new RollingVendorSpendBaselineValidator(
                new ArrayList<>(List.of(
                        new RollingVendorSpendBaselineRequiredTitleRule("rolling vendor spend baseline needs a value"),
                        new RollingVendorSpendBaselineTitleLengthRule(86400),
                        new RollingVendorSpendBaselineAllowedCodeRule(
                                new ArrayList<>(List.of("adaptive", "lenient", "default"))),
                        new RollingVendorSpendBaselineCodeLengthRule(86400))));
    }
}
