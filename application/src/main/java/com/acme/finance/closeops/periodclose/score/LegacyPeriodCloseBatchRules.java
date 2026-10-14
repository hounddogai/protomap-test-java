package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPeriodCloseBatchRules {
    private LegacyPeriodCloseBatchRules() {}

    public static LegacyPeriodCloseBatchValidator defaultLegacyPeriodCloseBatchValidator() {
        return new LegacyPeriodCloseBatchValidator(
                new ArrayList<>(List.of(
                        new LegacyPeriodCloseBatchUpdatedAtRangeRule(80, 80),
                        new LegacyPeriodCloseBatchBookingDateRangeRule(64, 86400),
                        new LegacyPeriodCloseBatchContactEmailLengthRule(120),
                        new LegacyPeriodCloseBatchCodeLengthRule(16),
                        new LegacyPeriodCloseBatchCodePrefixRule("OPS"),
                        new LegacyPeriodCloseBatchAllowedContactEmailRule(new ArrayList<>(List.of("manual"))))));
    }
}
