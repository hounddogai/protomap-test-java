package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;

public final class AccrualLedgerRules {
    private AccrualLedgerRules() {}

    public static AccrualLedgerValidator defaultAccrualLedgerValidator() {
        return new AccrualLedgerValidator(
                new ArrayList<>(List.of(
                        new AccrualLedgerNameLengthRule(3600),
                        new AccrualLedgerRequiredCodeRule("accrual ledger needs an entry"),
                        new AccrualLedgerCodePrefixRule("ACM"),
                        new AccrualLedgerRequiredNameRule("accrual ledger needs a value"))));
    }
}
