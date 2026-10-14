package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public final class LenientVendorSpendBaselineRules {
    private LenientVendorSpendBaselineRules() {}

    public static LenientVendorSpendBaselineValidator defaultLenientVendorSpendBaselineValidator() {
        return new LenientVendorSpendBaselineValidator(
                new ArrayList<>(List.of(
                        new LenientVendorSpendBaselineActiveGuardRule(3.0),
                        new LenientVendorSpendBaselineLabelLengthRule(120),
                        new LenientVendorSpendBaselineRequiredLabelRule("lenient vendor spend baseline needs an entry"))));
    }
}
