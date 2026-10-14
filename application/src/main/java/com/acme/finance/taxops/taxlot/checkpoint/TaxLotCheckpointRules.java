package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotCheckpointRules {
    private TaxLotCheckpointRules() {}

    public static TaxLotCheckpointValidator defaultTaxLotCheckpointValidator() {
        return new TaxLotCheckpointValidator(
                new ArrayList<>(List.of(
                        new TaxLotCheckpointRequiredTitleRule("tax lot checkpoint needs this field"),
                        new TaxLotCheckpointAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new TaxLotCheckpointCodePrefixRule("OPS"))));
    }
}
