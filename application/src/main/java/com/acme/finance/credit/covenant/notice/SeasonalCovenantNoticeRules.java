package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCovenantNoticeRules {
    private SeasonalCovenantNoticeRules() {}

    public static SeasonalCovenantNoticeValidator defaultSeasonalCovenantNoticeValidator() {
        return new SeasonalCovenantNoticeValidator(
                new ArrayList<>(List.of(
                        new SeasonalCovenantNoticeCodeLengthRule(3600),
                        new SeasonalCovenantNoticeDurationMinutesRangeRule(3600, 3600),
                        new SeasonalCovenantNoticeRequiredCodeRule("seasonal covenant notice needs this field"),
                        new SeasonalCovenantNoticeCodePrefixRule("ACM"))));
    }
}
