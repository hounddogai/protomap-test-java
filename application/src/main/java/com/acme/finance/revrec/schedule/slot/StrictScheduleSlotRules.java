package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.List;

public final class StrictScheduleSlotRules {
    private StrictScheduleSlotRules() {}

    public static StrictScheduleSlotValidator defaultStrictScheduleSlotValidator() {
        return new StrictScheduleSlotValidator(
                new ArrayList<>(List.of(
                        new StrictScheduleSlotTimezoneLengthRule(1000),
                        new StrictScheduleSlotChecksumLengthRule(86400),
                        new StrictScheduleSlotCodePrefixRule("Q"),
                        new StrictScheduleSlotRequiredTitleRule("strict schedule slot needs a value"))));
    }
}
