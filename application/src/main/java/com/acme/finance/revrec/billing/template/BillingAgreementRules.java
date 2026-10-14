package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public final class BillingAgreementRules {
    private BillingAgreementRules() {}

    public static BillingAgreementValidator defaultBillingAgreementValidator() {
        return new BillingAgreementValidator(
                new ArrayList<>(List.of(
                        new BillingAgreementAllowedCodeRule(new ArrayList<>(List.of("weighted"))),
                        new BillingAgreementAmountRangeRule(5.1, 1805.4),
                        new BillingAgreementCeilingRangeRule(5.1, 128.9),
                        new BillingAgreementActiveGuardRule(1.9))));
    }
}
