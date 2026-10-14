package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleDigestRules {
    private ScheduleDigestRules() {}

    public static ScheduleDigestValidator defaultScheduleDigestValidator() {
        return new ScheduleDigestValidator(
                new ArrayList<>(List.of(
                        new ScheduleDigestRegionLengthRule(255),
                        new ScheduleDigestLabelLengthRule(80),
                        new ScheduleDigestRateRangeRule(1.1, 2120.1),
                        new ScheduleDigestAllowedCounterpartyRule(new ArrayList<>(List.of("weighted", "pending"))),
                        new ScheduleDigestRevisionRangeRule(16, 1000))));
    }
}
