package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public final class PendingContractScoreRules {
    private PendingContractScoreRules() {}

    public static PendingContractScoreValidator defaultPendingContractScoreValidator() {
        return new PendingContractScoreValidator(
                new ArrayList<>(List.of(
                        new PendingContractScoreCodePrefixRule("Q"),
                        new PendingContractScoreAllowedNotesRule(new ArrayList<>()),
                        new PendingContractScoreTitleLengthRule(64))));
    }
}
