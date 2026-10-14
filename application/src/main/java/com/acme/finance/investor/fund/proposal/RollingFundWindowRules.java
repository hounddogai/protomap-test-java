package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RollingFundWindowRules {
    private RollingFundWindowRules() {}

    public static RollingFundWindowValidator defaultRollingFundWindowValidator() {
        return new RollingFundWindowValidator(
                new ArrayList<>(List.of(
                        new RollingFundWindowActiveGuardRule(3600),
                        new RollingFundWindowNameLengthRule(120),
                        new RollingFundWindowTagsLimitRule(120, new ArrayList<>(List.of("regional", "fallback", "strict"))),
                        new RollingFundWindowRequiredNameRule("rolling fund window needs a value"),
                        new RollingFundWindowFloorValueRangeRule(8.8, 1451.2))));
    }
}
