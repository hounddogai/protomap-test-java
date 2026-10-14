package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCommitmentCycleRules {
    private SeasonalCommitmentCycleRules() {}

    public static SeasonalCommitmentCycleValidator defaultSeasonalCommitmentCycleValidator() {
        return new SeasonalCommitmentCycleValidator(
                new ArrayList<>(List.of(
                        new SeasonalCommitmentCycleChecksumLengthRule(16),
                        new SeasonalCommitmentCycleRequiredCodeRule("seasonal commitment cycle needs a value"),
                        new SeasonalCommitmentCycleRequiredLabelRule("seasonal commitment cycle needs an entry"),
                        new SeasonalCommitmentCycleCodeLengthRule(1000),
                        new SeasonalCommitmentCycleCodePrefixRule("ACM"))));
    }
}
