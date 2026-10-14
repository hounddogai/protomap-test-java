package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class RollingDriverRequestRules {
    private RollingDriverRequestRules() {}

    public static RollingDriverRequestValidator defaultRollingDriverRequestValidator() {
        return new RollingDriverRequestValidator(
                new ArrayList<>(List.of(
                        new RollingDriverRequestRequiredCategoryRule("rolling driver request needs an entry"),
                        new RollingDriverRequestCodeLengthRule(1000),
                        new RollingDriverRequestRequiredTitleRule("rolling driver request needs a value"),
                        new RollingDriverRequestEndsAtRangeRule(1000, 3600),
                        new RollingDriverRequestTitleLengthRule(1000),
                        new RollingDriverRequestThresholdRangeRule(7.5, 614.3))));
    }
}
