package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public final class ManualLimitBreachAgreementRules {
    private ManualLimitBreachAgreementRules() {}

    public static ManualLimitBreachAgreementValidator defaultManualLimitBreachAgreementValidator() {
        return new ManualLimitBreachAgreementValidator(
                new ArrayList<>(List.of(
                        new ManualLimitBreachAgreementLabelLengthRule(3600),
                        new ManualLimitBreachAgreementCodePrefixRule("ACM"),
                        new ManualLimitBreachAgreementRevisionRangeRule(255, 3600),
                        new ManualLimitBreachAgreementCapacityRangeRule(120, 1000),
                        new ManualLimitBreachAgreementLocaleLengthRule(1000),
                        new ManualLimitBreachAgreementRequiredCodeRule("manual limit breach agreement needs a value"))));
    }
}
