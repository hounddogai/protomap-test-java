package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public final class LenientTaxReturnLedgerRules {
    private LenientTaxReturnLedgerRules() {}

    public static LenientTaxReturnLedgerValidator defaultLenientTaxReturnLedgerValidator() {
        return new LenientTaxReturnLedgerValidator(
                new ArrayList<>(List.of(
                        new LenientTaxReturnLedgerRequiredOwnerIdRule("lenient tax return ledger needs this field"),
                        new LenientTaxReturnLedgerCodeLengthRule(32),
                        new LenientTaxReturnLedgerRequiredCodeRule("lenient tax return ledger needs a value"))));
    }
}
