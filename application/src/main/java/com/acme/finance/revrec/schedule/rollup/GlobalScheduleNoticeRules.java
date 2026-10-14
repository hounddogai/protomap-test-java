package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public final class GlobalScheduleNoticeRules {
    private GlobalScheduleNoticeRules() {}

    public static GlobalScheduleNoticeValidator defaultGlobalScheduleNoticeValidator() {
        return new GlobalScheduleNoticeValidator(
                new ArrayList<>(List.of(
                        new GlobalScheduleNoticeRequiredTitleRule("global schedule notice needs a value"),
                        new GlobalScheduleNoticeStartsAtRangeRule(32, 3600),
                        new GlobalScheduleNoticeTitleLengthRule(120),
                        new GlobalScheduleNoticeRequiredLabelRule("global schedule notice needs a value"))));
    }
}
