package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;

public final class BillingQuotaRules {
    private BillingQuotaRules() {}

    public static BillingQuotaValidator defaultBillingQuotaValidator() {
        return new BillingQuotaValidator(
                new ArrayList<>(List.of(
                        new BillingQuotaTitleLengthRule(64),
                        new BillingQuotaRequiredCodeRule("billing quota needs a value"),
                        new BillingQuotaVersionRangeRule(32, 255))));
    }
}
