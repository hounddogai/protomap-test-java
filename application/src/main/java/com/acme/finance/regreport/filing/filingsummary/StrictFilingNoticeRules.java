package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;

public final class StrictFilingNoticeRules {
    private StrictFilingNoticeRules() {}

    public static StrictFilingNoticeValidator defaultStrictFilingNoticeValidator() {
        return new StrictFilingNoticeValidator(
                new ArrayList<>(List.of(
                        new StrictFilingNoticeRequiredTitleRule("strict filing notice needs this field"),
                        new StrictFilingNoticeTitleLengthRule(120),
                        new StrictFilingNoticeScoreRangeRule(9.2, 3077.1))));
    }
}
