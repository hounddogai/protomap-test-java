package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineExceptionRules {
    private CreditLineExceptionRules() {}

    public static CreditLineExceptionValidator defaultCreditLineExceptionValidator() {
        return new CreditLineExceptionValidator(
                new ArrayList<>(List.of(
                        new CreditLineExceptionRequiredTitleRule("credit line exception needs a value"),
                        new CreditLineExceptionRequiredCodeRule("credit line exception needs a value"),
                        new CreditLineExceptionPinnedGuardRule(5.9),
                        new CreditLineExceptionCodeLengthRule(3600),
                        new CreditLineExceptionAllowedCodeRule(new ArrayList<>(List.of("pending", "weighted", "weighted"))),
                        new CreditLineExceptionTenorDaysRangeRule(86400, 86400))));
    }
}
