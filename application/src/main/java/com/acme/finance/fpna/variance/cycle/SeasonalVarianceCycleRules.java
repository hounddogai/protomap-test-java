package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalVarianceCycleRules {
    private SeasonalVarianceCycleRules() {}

    public static SeasonalVarianceCycleValidator defaultSeasonalVarianceCycleValidator() {
        return new SeasonalVarianceCycleValidator(
                new ArrayList<>(List.of(
                        new SeasonalVarianceCycleRequiredLedgerCodeRule("seasonal variance cycle needs a value"),
                        new SeasonalVarianceCycleRequiredNameRule("seasonal variance cycle needs a value"),
                        new SeasonalVarianceCycleLedgerCodeLengthRule(32))));
    }
}
