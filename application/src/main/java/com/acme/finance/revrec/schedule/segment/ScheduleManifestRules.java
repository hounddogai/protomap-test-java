package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleManifestRules {
    private ScheduleManifestRules() {}

    public static ScheduleManifestValidator defaultScheduleManifestValidator() {
        return new ScheduleManifestValidator(
                new ArrayList<>(List.of(
                        new ScheduleManifestRequiredCurrencyRule("schedule manifest needs a value"),
                        new ScheduleManifestDiscountRangeRule(5.2, 2216.7),
                        new ScheduleManifestRequiredContactEmailRule("schedule manifest needs this field"))));
    }
}
