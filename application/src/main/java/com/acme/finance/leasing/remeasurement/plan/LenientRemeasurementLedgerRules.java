package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.List;

public final class LenientRemeasurementLedgerRules {
    private LenientRemeasurementLedgerRules() {}

    public static LenientRemeasurementLedgerValidator defaultLenientRemeasurementLedgerValidator() {
        return new LenientRemeasurementLedgerValidator(
                new ArrayList<>(List.of(
                        new LenientRemeasurementLedgerRequiredCodeRule("lenient remeasurement ledger needs an entry"),
                        new LenientRemeasurementLedgerExternalRefLengthRule(1000),
                        new LenientRemeasurementLedgerRequiredExternalRefRule("lenient remeasurement ledger needs an entry"))));
    }
}
