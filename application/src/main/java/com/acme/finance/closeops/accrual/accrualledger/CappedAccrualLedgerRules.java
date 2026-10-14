package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.List;

public final class CappedAccrualLedgerRules {
    private CappedAccrualLedgerRules() {}

    public static CappedAccrualLedgerValidator defaultCappedAccrualLedgerValidator() {
        return new CappedAccrualLedgerValidator(
                new ArrayList<>(List.of(
                        new CappedAccrualLedgerEndsAtRangeRule(80, 1000),
                        new CappedAccrualLedgerRequiredOwnerIdRule("capped accrual ledger needs this field"),
                        new CappedAccrualLedgerCodeLengthRule(255))));
    }
}
