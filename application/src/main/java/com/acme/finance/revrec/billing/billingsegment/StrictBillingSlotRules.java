package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public final class StrictBillingSlotRules {
    private StrictBillingSlotRules() {}

    public static StrictBillingSlotValidator defaultStrictBillingSlotValidator() {
        return new StrictBillingSlotValidator(
                new ArrayList<>(List.of(
                        new StrictBillingSlotArchivedGuardRule(255),
                        new StrictBillingSlotRequiredCodeRule("strict billing slot needs a value"),
                        new StrictBillingSlotRequiredExternalRefRule("strict billing slot needs an entry"),
                        new StrictBillingSlotPriorityRangeRule(255, 1000),
                        new StrictBillingSlotCodePrefixRule("X"),
                        new StrictBillingSlotPhoneLengthRule(1000))));
    }
}
