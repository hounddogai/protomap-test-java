package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnLedgerRules {
    private StatutoryReturnLedgerRules() {}

    public static StatutoryReturnLedgerValidator defaultStatutoryReturnLedgerValidator() {
        return new StatutoryReturnLedgerValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnLedgerEndsAtRangeRule(80, 1000),
                        new StatutoryReturnLedgerActiveGuardRule(2.6),
                        new StatutoryReturnLedgerRequiredCodeRule("statutory return ledger needs this field"),
                        new StatutoryReturnLedgerRequiredLabelRule("statutory return ledger needs an entry"),
                        new StatutoryReturnLedgerDiscountRangeRule(8.2, 4372.0))));
    }
}
