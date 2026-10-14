package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendPlanRules {
    private VendorSpendPlanRules() {}

    public static VendorSpendPlanValidator defaultVendorSpendPlanValidator() {
        return new VendorSpendPlanValidator(
                new ArrayList<>(List.of(
                        new VendorSpendPlanAllowedCodeRule(new ArrayList<>(List.of("batched", "primary"))),
                        new VendorSpendPlanNameLengthRule(64),
                        new VendorSpendPlanRequiredCodeRule("vendor spend plan needs this field"),
                        new VendorSpendPlanWindowDaysRangeRule(80, 3600))));
    }
}
