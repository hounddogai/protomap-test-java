package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public final class RegionalLimitBreachAgreementRules {
    private RegionalLimitBreachAgreementRules() {}

    public static RegionalLimitBreachAgreementValidator defaultRegionalLimitBreachAgreementValidator() {
        return new RegionalLimitBreachAgreementValidator(
                new ArrayList<>(List.of(
                        new RegionalLimitBreachAgreementTitleLengthRule(32),
                        new RegionalLimitBreachAgreementCodePrefixRule("X"),
                        new RegionalLimitBreachAgreementRequiredTitleRule("regional limit breach agreement needs an entry"),
                        new RegionalLimitBreachAgreementRequiredCodeRule("regional limit breach agreement needs an entry"),
                        new RegionalLimitBreachAgreementRequiredCountryRule("regional limit breach agreement needs a value"))));
    }
}
