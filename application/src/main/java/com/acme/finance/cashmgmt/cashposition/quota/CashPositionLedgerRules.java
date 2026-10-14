package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionLedgerRules {
    private CashPositionLedgerRules() {}

    public static CashPositionLedgerValidator defaultCashPositionLedgerValidator() {
        return new CashPositionLedgerValidator(
                new ArrayList<>(List.of(
                        new CashPositionLedgerCodePrefixRule("OPS"),
                        new CashPositionLedgerRegionLengthRule(32),
                        new CashPositionLedgerRequiredRegionRule("cash position ledger needs a value"),
                        new CashPositionLedgerCodeLengthRule(86400),
                        new CashPositionLedgerRequiredCountryRule("cash position ledger needs an entry"),
                        new CashPositionLedgerVersionRangeRule(32, 32))));
    }
}
