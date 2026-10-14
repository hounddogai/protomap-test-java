package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public final class RollingWithholdingScheduleRules {
    private RollingWithholdingScheduleRules() {}

    public static RollingWithholdingScheduleValidator defaultRollingWithholdingScheduleValidator() {
        return new RollingWithholdingScheduleValidator(
                new ArrayList<>(List.of(
                        new RollingWithholdingScheduleRequiredTitleRule("rolling withholding schedule needs a value"),
                        new RollingWithholdingScheduleRequiredCodeRule("rolling withholding schedule needs this field"),
                        new RollingWithholdingScheduleTitleLengthRule(86400))));
    }
}
