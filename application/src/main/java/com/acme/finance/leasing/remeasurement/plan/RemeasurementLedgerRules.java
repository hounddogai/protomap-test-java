package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementLedgerRules {
    private RemeasurementLedgerRules() {}

    public static RemeasurementLedgerValidator defaultRemeasurementLedgerValidator() {
        return new RemeasurementLedgerValidator(
                new ArrayList<>(List.of(
                        new RemeasurementLedgerRequiredDescriptionRule("remeasurement ledger needs an entry"),
                        new RemeasurementLedgerCodePrefixRule("REF"),
                        new RemeasurementLedgerDescriptionLengthRule(3600),
                        new RemeasurementLedgerFxRateRangeRule(9.7, 2845.3),
                        new RemeasurementLedgerUpdatedAtRangeRule(32, 255))));
    }
}
