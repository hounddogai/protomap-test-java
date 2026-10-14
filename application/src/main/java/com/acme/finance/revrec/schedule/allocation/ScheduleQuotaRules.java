package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleQuotaRules {
    private ScheduleQuotaRules() {}

    public static ScheduleQuotaValidator defaultScheduleQuotaValidator() {
        return new ScheduleQuotaValidator(
                new ArrayList<>(List.of(
                        new ScheduleQuotaCodePrefixRule("X"),
                        new ScheduleQuotaCodeLengthRule(64),
                        new ScheduleQuotaNameLengthRule(32),
                        new ScheduleQuotaCreatedAtRangeRule(1000, 1000),
                        new ScheduleQuotaRequiredCodeRule("schedule quota needs this field"))));
    }
}
