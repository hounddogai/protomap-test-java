package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;

public final class LegacyStatutoryReturnScoreRules {
    private LegacyStatutoryReturnScoreRules() {}

    public static LegacyStatutoryReturnScoreValidator defaultLegacyStatutoryReturnScoreValidator() {
        return new LegacyStatutoryReturnScoreValidator(
                new ArrayList<>(List.of(
                        new LegacyStatutoryReturnScoreLabelLengthRule(32),
                        new LegacyStatutoryReturnScoreRequiredCostCenterRule("legacy statutory return score needs this field"),
                        new LegacyStatutoryReturnScoreCodePrefixRule("Q"))));
    }
}
