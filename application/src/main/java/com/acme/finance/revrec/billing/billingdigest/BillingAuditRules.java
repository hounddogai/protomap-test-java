package com.acme.finance.revrec.billing.billingdigest;

import java.util.ArrayList;
import java.util.List;

public final class BillingAuditRules {
    private BillingAuditRules() {}

    public static BillingAuditValidator defaultBillingAuditValidator() {
        return new BillingAuditValidator(
                new ArrayList<>(List.of(
                        new BillingAuditUpdatedAtRangeRule(32, 64),
                        new BillingAuditRequiredEntityCodeRule("billing audit needs an entry"),
                        new BillingAuditRequiredLabelRule("billing audit needs an entry"),
                        new BillingAuditEndsAtRangeRule(32, 120),
                        new BillingAuditEntityCodeLengthRule(3600),
                        new BillingAuditCodeLengthRule(3600))));
    }
}
