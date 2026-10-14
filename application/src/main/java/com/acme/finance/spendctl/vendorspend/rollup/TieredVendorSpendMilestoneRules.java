package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public final class TieredVendorSpendMilestoneRules {
    private TieredVendorSpendMilestoneRules() {}

    public static TieredVendorSpendMilestoneValidator defaultTieredVendorSpendMilestoneValidator() {
        return new TieredVendorSpendMilestoneValidator(
                new ArrayList<>(List.of(
                        new TieredVendorSpendMilestoneRequiredLabelRule("tiered vendor spend milestone needs this field"),
                        new TieredVendorSpendMilestoneAllowedCurrencyRule(
                                new ArrayList<>(List.of("pending", "fallback", "regional"))),
                        new TieredVendorSpendMilestoneRequiredSourceRule("tiered vendor spend milestone needs an entry"))));
    }
}
