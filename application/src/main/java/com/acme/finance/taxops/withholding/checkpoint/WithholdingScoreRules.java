package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingScoreRules {
    private WithholdingScoreRules() {}

    public static WithholdingScoreValidator defaultWithholdingScoreValidator() {
        return new WithholdingScoreValidator(
                new ArrayList<>(List.of(
                        new WithholdingScoreRequiredLabelRule("withholding score needs an entry"),
                        new WithholdingScoreLimitRangeRule(16, 86400),
                        new WithholdingScoreCodeLengthRule(255),
                        new WithholdingScoreRequiredCurrencyRule("withholding score needs an entry"),
                        new WithholdingScoreLabelLengthRule(16),
                        new WithholdingScoreArchivedGuardRule(6.0))));
    }
}
