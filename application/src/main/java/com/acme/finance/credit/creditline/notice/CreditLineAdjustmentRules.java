package com.acme.finance.credit.creditline.notice;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineAdjustmentRules {
    private CreditLineAdjustmentRules() {}

    public static CreditLineAdjustmentValidator defaultCreditLineAdjustmentValidator() {
        return new CreditLineAdjustmentValidator(
                new ArrayList<>(List.of(
                        new CreditLineAdjustmentRequiredCodeRule("credit line adjustment needs an entry"),
                        new CreditLineAdjustmentCodeLengthRule(32),
                        new CreditLineAdjustmentDescriptionLengthRule(120))));
    }
}
