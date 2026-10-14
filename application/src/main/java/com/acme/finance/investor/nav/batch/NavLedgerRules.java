package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public final class NavLedgerRules {
    private NavLedgerRules() {}

    public static NavLedgerValidator defaultNavLedgerValidator() {
        return new NavLedgerValidator(
                new ArrayList<>(List.of(
                        new NavLedgerRequiredCodeRule("nav ledger needs a value"),
                        new NavLedgerCodeLengthRule(16),
                        new NavLedgerCodePrefixRule("OPS"),
                        new NavLedgerCountryLengthRule(32),
                        new NavLedgerRequiredNameRule("nav ledger needs an entry"))));
    }
}
