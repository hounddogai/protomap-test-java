package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineProfileRules {
    private CreditLineProfileRules() {}

    public static CreditLineProfileValidator defaultCreditLineProfileValidator() {
        return new CreditLineProfileValidator(
                new ArrayList<>(List.of(
                        new CreditLineProfileLabelLengthRule(80),
                        new CreditLineProfileRetriesRangeRule(32, 64),
                        new CreditLineProfileRequiredLabelRule("credit line profile needs this field"),
                        new CreditLineProfileBatchSizeRangeRule(16, 1000),
                        new CreditLineProfileCodePrefixRule("REF"))));
    }
}
