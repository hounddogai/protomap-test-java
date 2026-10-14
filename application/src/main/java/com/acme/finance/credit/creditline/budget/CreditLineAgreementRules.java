package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineAgreementRules {
    private CreditLineAgreementRules() {}

    public static CreditLineAgreementValidator defaultCreditLineAgreementValidator() {
        return new CreditLineAgreementValidator(
                new ArrayList<>(List.of(
                        new CreditLineAgreementMinimumRangeRule(5.5, 3491.0),
                        new CreditLineAgreementCurrencyLengthRule(255),
                        new CreditLineAgreementCodeLengthRule(1000),
                        new CreditLineAgreementRequiredCurrencyRule("credit line agreement needs this field"),
                        new CreditLineAgreementCodePrefixRule("X"))));
    }
}
