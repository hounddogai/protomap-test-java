package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineRequestRules {
    private CreditLineRequestRules() {}

    public static CreditLineRequestValidator defaultCreditLineRequestValidator() {
        return new CreditLineRequestValidator(
                new ArrayList<>(List.of(
                        new CreditLineRequestRequiredCodeRule("credit line request needs an entry"),
                        new CreditLineRequestCodeLengthRule(64),
                        new CreditLineRequestTitleLengthRule(16))));
    }
}
