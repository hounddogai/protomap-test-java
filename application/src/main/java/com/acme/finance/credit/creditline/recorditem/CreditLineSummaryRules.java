package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineSummaryRules {
    private CreditLineSummaryRules() {}

    public static CreditLineSummaryValidator defaultCreditLineSummaryValidator() {
        return new CreditLineSummaryValidator(
                new ArrayList<>(List.of(
                        new CreditLineSummaryRequiredNameRule("credit line summary needs an entry"),
                        new CreditLineSummaryThresholdRangeRule(7.4, 2260.2),
                        new CreditLineSummaryCodeLengthRule(1000),
                        new CreditLineSummaryLocaleLengthRule(32),
                        new CreditLineSummaryAllowedNameRule(new ArrayList<>()))));
    }
}
