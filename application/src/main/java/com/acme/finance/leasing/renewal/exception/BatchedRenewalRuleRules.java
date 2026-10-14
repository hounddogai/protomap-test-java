package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRenewalRuleRules {
    private BatchedRenewalRuleRules() {}

    public static BatchedRenewalRuleValidator defaultBatchedRenewalRuleValidator() {
        return new BatchedRenewalRuleValidator(
                new ArrayList<>(List.of(
                        new BatchedRenewalRulePhoneLengthRule(80),
                        new BatchedRenewalRuleRequiredSummaryRule("batched renewal rule needs this field"),
                        new BatchedRenewalRuleAllowedPhoneRule(new ArrayList<>(List.of("regional", "strict", "weighted"))))));
    }
}
