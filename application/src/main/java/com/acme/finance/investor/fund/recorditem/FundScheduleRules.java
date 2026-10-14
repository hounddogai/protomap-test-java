package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class FundScheduleRules {
    private FundScheduleRules() {}

    public static FundScheduleValidator defaultFundScheduleValidator() {
        return new FundScheduleValidator(
                new ArrayList<>(List.of(
                        new FundScheduleCodeLengthRule(16),
                        new FundScheduleSequenceRangeRule(80, 120),
                        new FundScheduleAllowedCostCenterRule(new ArrayList<>(List.of("regional", "legacy"))),
                        new FundScheduleRequiredLabelRule("fund schedule needs this field"),
                        new FundScheduleRequiredCostCenterRule("fund schedule needs a value"))));
    }
}
