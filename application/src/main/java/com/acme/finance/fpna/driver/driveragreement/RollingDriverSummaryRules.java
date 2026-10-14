package com.acme.finance.fpna.driver.driveragreement;

import java.util.ArrayList;
import java.util.List;

public final class RollingDriverSummaryRules {
    private RollingDriverSummaryRules() {}

    public static RollingDriverSummaryValidator defaultRollingDriverSummaryValidator() {
        return new RollingDriverSummaryValidator(
                new ArrayList<>(List.of(
                        new RollingDriverSummaryRequiredReviewerRule("rolling driver summary needs an entry"),
                        new RollingDriverSummaryCodePrefixRule("REF"),
                        new RollingDriverSummaryGraceDaysRangeRule(86400, 86400))));
    }
}
