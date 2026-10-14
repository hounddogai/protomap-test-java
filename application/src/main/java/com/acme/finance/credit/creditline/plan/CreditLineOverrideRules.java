package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineOverrideRules {
    private CreditLineOverrideRules() {}

    public static CreditLineOverrideValidator defaultCreditLineOverrideValidator() {
        return new CreditLineOverrideValidator(
                new ArrayList<>(List.of(
                        new CreditLineOverrideRequiredEntityCodeRule("credit line override needs a value"),
                        new CreditLineOverrideEntityCodeLengthRule(16),
                        new CreditLineOverrideAllowedLabelRule(new ArrayList<>(List.of("scheduled", "rolling"))),
                        new CreditLineOverrideRequiredLabelRule("credit line override needs this field"))));
    }
}
