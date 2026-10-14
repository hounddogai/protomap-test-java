package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public final class DefaultHeadcountPlanPreferenceRules {
    private DefaultHeadcountPlanPreferenceRules() {}

    public static DefaultHeadcountPlanPreferenceValidator defaultDefaultHeadcountPlanPreferenceValidator() {
        return new DefaultHeadcountPlanPreferenceValidator(
                new ArrayList<>(List.of(
                        new DefaultHeadcountPlanPreferenceCounterpartyLengthRule(16),
                        new DefaultHeadcountPlanPreferenceRequiredNameRule("default headcount plan preference needs an entry"),
                        new DefaultHeadcountPlanPreferenceValueDateRangeRule(80, 80),
                        new DefaultHeadcountPlanPreferenceRetriesRangeRule(120, 120))));
    }
}
