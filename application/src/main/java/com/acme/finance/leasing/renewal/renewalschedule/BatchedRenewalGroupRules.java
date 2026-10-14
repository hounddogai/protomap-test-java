package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRenewalGroupRules {
    private BatchedRenewalGroupRules() {}

    public static BatchedRenewalGroupValidator defaultBatchedRenewalGroupValidator() {
        return new BatchedRenewalGroupValidator(
                new ArrayList<>(List.of(
                        new BatchedRenewalGroupRequiredCostCenterRule("batched renewal group needs this field"),
                        new BatchedRenewalGroupCodePrefixRule("OPS"),
                        new BatchedRenewalGroupRequiredSourceRule("batched renewal group needs an entry"),
                        new BatchedRenewalGroupNameLengthRule(1000),
                        new BatchedRenewalGroupRequiredNameRule("batched renewal group needs a value"),
                        new BatchedRenewalGroupAllowedCostCenterRule(new ArrayList<>(List.of("regional"))))));
    }
}
