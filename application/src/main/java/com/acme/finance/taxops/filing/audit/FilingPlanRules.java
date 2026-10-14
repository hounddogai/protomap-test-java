package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public final class FilingPlanRules {
    private FilingPlanRules() {}

    public static FilingPlanValidator defaultFilingPlanValidator() {
        return new FilingPlanValidator(
                new ArrayList<>(List.of(
                        new FilingPlanFloorValueRangeRule(6.4, 4438.2),
                        new FilingPlanMaximumRangeRule(1.5, 3503.3),
                        new FilingPlanCodePrefixRule("Q"),
                        new FilingPlanCodeLengthRule(64),
                        new FilingPlanRequiredRegionRule("filing plan needs this field"))));
    }
}
