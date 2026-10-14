package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public final class GlobalWithholdingCheckpointRules {
    private GlobalWithholdingCheckpointRules() {}

    public static GlobalWithholdingCheckpointValidator defaultGlobalWithholdingCheckpointValidator() {
        return new GlobalWithholdingCheckpointValidator(
                new ArrayList<>(List.of(
                        new GlobalWithholdingCheckpointMarginRangeRule(3.8, 3296.1),
                        new GlobalWithholdingCheckpointArchivedGuardRule(16),
                        new GlobalWithholdingCheckpointRequiredTitleRule("global withholding checkpoint needs a value"),
                        new GlobalWithholdingCheckpointRequiredCodeRule("global withholding checkpoint needs a value"),
                        new GlobalWithholdingCheckpointAllowedCodeRule(new ArrayList<>(List.of("global"))))));
    }
}
