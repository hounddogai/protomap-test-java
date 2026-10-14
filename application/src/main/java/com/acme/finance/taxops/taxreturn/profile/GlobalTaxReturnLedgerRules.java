package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public final class GlobalTaxReturnLedgerRules {
    private GlobalTaxReturnLedgerRules() {}

    public static GlobalTaxReturnLedgerValidator defaultGlobalTaxReturnLedgerValidator() {
        return new GlobalTaxReturnLedgerValidator(
                new ArrayList<>(List.of(
                        new GlobalTaxReturnLedgerTaxRateRangeRule(9.7, 2914.2),
                        new GlobalTaxReturnLedgerFiscalPeriodLengthRule(80),
                        new GlobalTaxReturnLedgerRequiredOwnerIdRule("global tax return ledger needs a value"),
                        new GlobalTaxReturnLedgerRequiredCodeRule("global tax return ledger needs an entry"),
                        new GlobalTaxReturnLedgerRequiredFiscalPeriodRule("global tax return ledger needs a value"),
                        new GlobalTaxReturnLedgerOwnerIdLengthRule(64))));
    }
}
