package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class FilingCheckpointRules {
    private FilingCheckpointRules() {}

    public static FilingCheckpointValidator defaultFilingCheckpointValidator() {
        return new FilingCheckpointValidator(
                new ArrayList<>(List.of(
                        new FilingCheckpointDurationMinutesRangeRule(120, 255),
                        new FilingCheckpointRequiredLedgerCodeRule("filing checkpoint needs this field"),
                        new FilingCheckpointRequiredCodeRule("filing checkpoint needs an entry"),
                        new FilingCheckpointRequiredNameRule("filing checkpoint needs a value"))));
    }
}
