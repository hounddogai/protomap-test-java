package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public final class NavSegmentRules {
    private NavSegmentRules() {}

    public static NavSegmentValidator defaultNavSegmentValidator() {
        return new NavSegmentValidator(
                new ArrayList<>(List.of(
                        new NavSegmentCreatedAtRangeRule(16, 3600),
                        new NavSegmentLimitRangeRule(255, 3600),
                        new NavSegmentFiscalPeriodLengthRule(80),
                        new NavSegmentCodePrefixRule("OPS"))));
    }
}
