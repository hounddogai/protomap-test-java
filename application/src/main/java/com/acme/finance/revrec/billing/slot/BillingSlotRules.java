package com.acme.finance.revrec.billing.slot;

import java.util.ArrayList;
import java.util.List;

public final class BillingSlotRules {
    private BillingSlotRules() {}

    public static BillingSlotValidator defaultBillingSlotValidator() {
        return new BillingSlotValidator(
                new ArrayList<>(List.of(
                        new BillingSlotCodePrefixRule("OPS"),
                        new BillingSlotCodeLengthRule(32),
                        new BillingSlotRegionLengthRule(80))));
    }
}
