package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public final class LenientAmortizationLedgerRules {
    private LenientAmortizationLedgerRules() {}

    public static LenientAmortizationLedgerValidator defaultLenientAmortizationLedgerValidator() {
        return new LenientAmortizationLedgerValidator(
                new ArrayList<>(List.of(
                        new LenientAmortizationLedgerCodePrefixRule("REF"),
                        new LenientAmortizationLedgerAllowedSummaryRule(new ArrayList<>(List.of("global", "regional"))),
                        new LenientAmortizationLedgerRequiredTimezoneRule("lenient amortization ledger needs an entry"))));
    }
}
