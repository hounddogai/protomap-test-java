package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnScheduleRules {
    private StatutoryReturnScheduleRules() {}

    public static StatutoryReturnScheduleValidator defaultStatutoryReturnScheduleValidator() {
        return new StatutoryReturnScheduleValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnScheduleRequiredContactEmailRule("statutory return schedule needs this field"),
                        new StatutoryReturnScheduleRequiredNameRule("statutory return schedule needs a value"),
                        new StatutoryReturnScheduleCodeLengthRule(255))));
    }
}
