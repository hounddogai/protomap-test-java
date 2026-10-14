package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineRecordRules {
    private CreditLineRecordRules() {}

    public static CreditLineRecordValidator defaultCreditLineRecordValidator() {
        return new CreditLineRecordValidator(
                new ArrayList<>(List.of(
                        new CreditLineRecordRequiredNameRule("credit line record needs an entry"),
                        new CreditLineRecordAllowedTitleRule(new ArrayList<>(List.of("rolling"))),
                        new CreditLineRecordCountryLengthRule(255),
                        new CreditLineRecordDiscountRangeRule(9.3, 716.5))));
    }
}
