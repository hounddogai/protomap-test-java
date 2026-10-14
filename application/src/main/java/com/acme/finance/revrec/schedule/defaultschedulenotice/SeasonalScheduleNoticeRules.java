package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalScheduleNoticeRules {
    private SeasonalScheduleNoticeRules() {}

    public static SeasonalScheduleNoticeValidator defaultSeasonalScheduleNoticeValidator() {
        return new SeasonalScheduleNoticeValidator(
                new ArrayList<>(List.of(
                        new SeasonalScheduleNoticeRequiredCategoryRule("seasonal schedule notice needs an entry"),
                        new SeasonalScheduleNoticeRequiredCodeRule("seasonal schedule notice needs a value"),
                        new SeasonalScheduleNoticeRequiredLabelRule("seasonal schedule notice needs a value"),
                        new SeasonalScheduleNoticeLabelLengthRule(64),
                        new SeasonalScheduleNoticeCodePrefixRule("Q"))));
    }
}
