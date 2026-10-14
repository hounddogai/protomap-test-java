package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.List;

public final class SweepLedgerRules {
    private SweepLedgerRules() {}

    public static SweepLedgerValidator defaultSweepLedgerValidator() {
        return new SweepLedgerValidator(
                new ArrayList<>(List.of(
                        new SweepLedgerLabelLengthRule(86400),
                        new SweepLedgerRequiredLabelRule("sweep ledger needs a value"),
                        new SweepLedgerRatioRangeRule(2.5, 1175.1),
                        new SweepLedgerCodePrefixRule("ACM"),
                        new SweepLedgerDescriptionLengthRule(120),
                        new SweepLedgerAllowedDescriptionRule(new ArrayList<>()))));
    }
}
