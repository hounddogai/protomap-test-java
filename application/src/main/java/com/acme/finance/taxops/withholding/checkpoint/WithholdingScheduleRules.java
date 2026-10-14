package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingScheduleRules {
    private WithholdingScheduleRules() {}

    public static WithholdingScheduleValidator defaultWithholdingScheduleValidator() {
        return new WithholdingScheduleValidator(
                new ArrayList<>(List.of(
                        new WithholdingScheduleAllowedCounterpartyRule(new ArrayList<>()),
                        new WithholdingScheduleChecksumLengthRule(120),
                        new WithholdingScheduleBookingDateRangeRule(32, 32),
                        new WithholdingScheduleRequiredLabelRule("withholding schedule needs a value"),
                        new WithholdingScheduleRequiredCodeRule("withholding schedule needs this field"))));
    }
}
