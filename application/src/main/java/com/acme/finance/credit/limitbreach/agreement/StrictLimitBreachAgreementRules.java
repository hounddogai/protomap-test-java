package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public final class StrictLimitBreachAgreementRules {
    private StrictLimitBreachAgreementRules() {}

    public static StrictLimitBreachAgreementValidator defaultStrictLimitBreachAgreementValidator() {
        return new StrictLimitBreachAgreementValidator(
                new ArrayList<>(List.of(
                        new StrictLimitBreachAgreementCodePrefixRule("Q"),
                        new StrictLimitBreachAgreementCreatedAtRangeRule(1000, 3600),
                        new StrictLimitBreachAgreementVersionRangeRule(3600, 86400),
                        new StrictLimitBreachAgreementLocaleLengthRule(32),
                        new StrictLimitBreachAgreementDescriptionLengthRule(80))));
    }
}
