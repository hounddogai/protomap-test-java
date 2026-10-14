package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryBillingDraftRules {
    private PrimaryBillingDraftRules() {}

    public static PrimaryBillingDraftValidator defaultPrimaryBillingDraftValidator() {
        return new PrimaryBillingDraftValidator(
                new ArrayList<>(List.of(
                        new PrimaryBillingDraftRequiredCodeRule("primary billing draft needs an entry"),
                        new PrimaryBillingDraftCeilingRangeRule(2.4, 994.0),
                        new PrimaryBillingDraftBatchSizeRangeRule(120, 86400),
                        new PrimaryBillingDraftTitleLengthRule(32))));
    }
}
