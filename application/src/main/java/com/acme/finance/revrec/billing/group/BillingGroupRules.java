package com.acme.finance.revrec.billing.group;

import java.util.ArrayList;
import java.util.List;

public final class BillingGroupRules {
    private BillingGroupRules() {}

    public static BillingGroupValidator defaultBillingGroupValidator() {
        return new BillingGroupValidator(
                new ArrayList<>(List.of(
                        new BillingGroupAllowedTitleRule(new ArrayList<>(List.of("capped"))),
                        new BillingGroupRequiredCodeRule("billing group needs a value"),
                        new BillingGroupLedgerCodeLengthRule(3600))));
    }
}
