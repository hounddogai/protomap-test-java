package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationLedgerRules {
    private AmortizationLedgerRules() {}

    public static AmortizationLedgerValidator defaultAmortizationLedgerValidator() {
        return new AmortizationLedgerValidator(
                new ArrayList<>(List.of(
                        new AmortizationLedgerLabelLengthRule(64),
                        new AmortizationLedgerCostCenterLengthRule(1000),
                        new AmortizationLedgerAllowedCodeRule(new ArrayList<>(List.of("global", "scheduled"))),
                        new AmortizationLedgerCurrencyLengthRule(3600),
                        new AmortizationLedgerRequiredLabelRule("amortization ledger needs this field"),
                        new AmortizationLedgerRequiredCurrencyRule("amortization ledger needs this field"))));
    }
}
