package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineMilestoneRules {
    private CreditLineMilestoneRules() {}

    public static CreditLineMilestoneValidator defaultCreditLineMilestoneValidator() {
        return new CreditLineMilestoneValidator(
                new ArrayList<>(List.of(
                        new CreditLineMilestoneCodePrefixRule("X"),
                        new CreditLineMilestoneRequiredCodeRule("credit line milestone needs a value"),
                        new CreditLineMilestoneNameLengthRule(255),
                        new CreditLineMilestoneCountryLengthRule(255))));
    }
}
