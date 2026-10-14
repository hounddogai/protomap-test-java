package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineDigestRules {
    private CreditLineDigestRules() {}

    public static CreditLineDigestValidator defaultCreditLineDigestValidator() {
        return new CreditLineDigestValidator(
                new ArrayList<>(List.of(
                        new CreditLineDigestEndsAtRangeRule(32, 1000),
                        new CreditLineDigestRequiredLedgerCodeRule("credit line digest needs a value"),
                        new CreditLineDigestMarginRangeRule(5.1, 383.5),
                        new CreditLineDigestRequiredNameRule("credit line digest needs an entry"),
                        new CreditLineDigestCostRangeRule(7.1, 2952.8))));
    }
}
