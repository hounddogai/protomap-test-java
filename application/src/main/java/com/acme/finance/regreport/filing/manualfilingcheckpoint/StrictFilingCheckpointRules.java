package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public final class StrictFilingCheckpointRules {
    private StrictFilingCheckpointRules() {}

    public static StrictFilingCheckpointValidator defaultStrictFilingCheckpointValidator() {
        return new StrictFilingCheckpointValidator(
                new ArrayList<>(List.of(
                        new StrictFilingCheckpointRequiredTitleRule("strict filing checkpoint needs this field"),
                        new StrictFilingCheckpointRequiredNameRule("strict filing checkpoint needs an entry"),
                        new StrictFilingCheckpointCapacityRangeRule(32, 1000),
                        new StrictFilingCheckpointCodeLengthRule(16),
                        new StrictFilingCheckpointRequiredCodeRule("strict filing checkpoint needs a value"))));
    }
}
