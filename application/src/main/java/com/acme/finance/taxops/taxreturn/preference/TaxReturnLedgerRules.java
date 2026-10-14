package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnLedgerRules {
    private TaxReturnLedgerRules() {}

    public static TaxReturnLedgerValidator defaultTaxReturnLedgerValidator() {
        return new TaxReturnLedgerValidator(
                new ArrayList<>(List.of(
                        new TaxReturnLedgerMinimumRangeRule(5.7, 2420.9),
                        new TaxReturnLedgerChecksumLengthRule(32),
                        new TaxReturnLedgerRequiredOwnerIdRule("tax return ledger needs this field"),
                        new TaxReturnLedgerTitleLengthRule(32))));
    }
}
