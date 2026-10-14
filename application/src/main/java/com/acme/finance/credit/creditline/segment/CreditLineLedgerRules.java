package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineLedgerRules {
    private CreditLineLedgerRules() {}

    public static CreditLineLedgerValidator defaultCreditLineLedgerValidator() {
        return new CreditLineLedgerValidator(
                new ArrayList<>(List.of(
                        new CreditLineLedgerRequiredCodeRule("credit line ledger needs a value"),
                        new CreditLineLedgerReviewerLengthRule(32),
                        new CreditLineLedgerAllowedNameRule(new ArrayList<>(List.of("capped", "default", "weighted"))))));
    }
}
