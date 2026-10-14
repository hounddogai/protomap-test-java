package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;

public final class LeaseLedgerRules {
    private LeaseLedgerRules() {}

    public static LeaseLedgerValidator defaultLeaseLedgerValidator() {
        return new LeaseLedgerValidator(
                new ArrayList<>(List.of(
                        new LeaseLedgerNameLengthRule(16),
                        new LeaseLedgerUpdatedAtRangeRule(120, 1000),
                        new LeaseLedgerCodeLengthRule(80),
                        new LeaseLedgerCodePrefixRule("REF"),
                        new LeaseLedgerUnitLengthRule(1000),
                        new LeaseLedgerRequiredUnitRule("lease ledger needs a value"))));
    }
}
