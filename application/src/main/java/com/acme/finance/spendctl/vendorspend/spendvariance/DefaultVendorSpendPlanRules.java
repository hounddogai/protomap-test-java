package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public final class DefaultVendorSpendPlanRules {
    private DefaultVendorSpendPlanRules() {}

    public static DefaultVendorSpendPlanValidator defaultDefaultVendorSpendPlanValidator() {
        return new DefaultVendorSpendPlanValidator(
                new ArrayList<>(List.of(
                        new DefaultVendorSpendPlanCostRangeRule(2.7, 3456.8),
                        new DefaultVendorSpendPlanLabelLengthRule(120),
                        new DefaultVendorSpendPlanAllowedCodeRule(new ArrayList<>(List.of("adaptive"))),
                        new DefaultVendorSpendPlanTitleLengthRule(16),
                        new DefaultVendorSpendPlanRequiredCodeRule("default vendor spend plan needs an entry"))));
    }
}
