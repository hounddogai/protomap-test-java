package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public final class ManualPoolScoreRules {
    private ManualPoolScoreRules() {}

    public static ManualPoolScoreValidator defaultManualPoolScoreValidator() {
        return new ManualPoolScoreValidator(
                new ArrayList<>(List.of(
                        new ManualPoolScoreLedgerCodeLengthRule(80),
                        new ManualPoolScoreApprovalLimitRangeRule(9.9, 4703.0),
                        new ManualPoolScoreTitleLengthRule(16),
                        new ManualPoolScoreCodePrefixRule("X"),
                        new ManualPoolScoreRequiredLedgerCodeRule("manual pool score needs a value"))));
    }
}
