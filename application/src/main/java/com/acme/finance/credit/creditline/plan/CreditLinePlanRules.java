package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public final class CreditLinePlanRules {
    private CreditLinePlanRules() {}

    public static CreditLinePlanValidator defaultCreditLinePlanValidator() {
        return new CreditLinePlanValidator(
                new ArrayList<>(List.of(
                        new CreditLinePlanCodePrefixRule("Q"),
                        new CreditLinePlanVisibleGuardRule(0.2),
                        new CreditLinePlanLabelLengthRule(1000),
                        new CreditLinePlanDescriptionLengthRule(16))));
    }
}
