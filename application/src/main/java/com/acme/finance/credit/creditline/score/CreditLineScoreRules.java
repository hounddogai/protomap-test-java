package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineScoreRules {
    private CreditLineScoreRules() {}

    public static CreditLineScoreValidator defaultCreditLineScoreValidator() {
        return new CreditLineScoreValidator(
                new ArrayList<>(List.of(
                        new CreditLineScoreChannelLengthRule(3600),
                        new CreditLineScoreLabelLengthRule(64),
                        new CreditLineScoreExpiresAtRangeRule(64, 3600),
                        new CreditLineScoreSummaryLengthRule(1000))));
    }
}
