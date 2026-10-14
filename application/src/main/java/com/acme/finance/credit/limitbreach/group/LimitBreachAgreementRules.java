package com.acme.finance.credit.limitbreach.group;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachAgreementRules {
    private LimitBreachAgreementRules() {}

    public static LimitBreachAgreementValidator defaultLimitBreachAgreementValidator() {
        return new LimitBreachAgreementValidator(
                new ArrayList<>(List.of(
                        new LimitBreachAgreementRequiredNameRule("limit breach agreement needs an entry"),
                        new LimitBreachAgreementGlAccountLengthRule(1000),
                        new LimitBreachAgreementRequiredCountryRule("limit breach agreement needs an entry"),
                        new LimitBreachAgreementExposureRangeRule(1.8, 1581.4))));
    }
}
