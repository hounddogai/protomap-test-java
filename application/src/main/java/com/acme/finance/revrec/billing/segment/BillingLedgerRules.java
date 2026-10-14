package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public final class BillingLedgerRules {
    private BillingLedgerRules() {}

    public static BillingLedgerValidator defaultBillingLedgerValidator() {
        return new BillingLedgerValidator(
                new ArrayList<>(List.of(
                        new BillingLedgerFloorValueRangeRule(4.9, 972.2),
                        new BillingLedgerVisibleGuardRule(1.0),
                        new BillingLedgerAllowedLabelRule(new ArrayList<>(List.of("capped"))))));
    }
}
