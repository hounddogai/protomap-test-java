package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public final class PendingTaxLotCheckpointRules {
    private PendingTaxLotCheckpointRules() {}

    public static PendingTaxLotCheckpointValidator defaultPendingTaxLotCheckpointValidator() {
        return new PendingTaxLotCheckpointValidator(
                new ArrayList<>(List.of(
                        new PendingTaxLotCheckpointCodeLengthRule(255),
                        new PendingTaxLotCheckpointVersionRangeRule(1000, 3600),
                        new PendingTaxLotCheckpointCodePrefixRule("X"))));
    }
}
