package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPeriodCloseNoticeRules {
    private GlobalPeriodCloseNoticeRules() {}

    public static GlobalPeriodCloseNoticeValidator defaultGlobalPeriodCloseNoticeValidator() {
        return new GlobalPeriodCloseNoticeValidator(
                new ArrayList<>(List.of(
                        new GlobalPeriodCloseNoticeCounterpartyLengthRule(16),
                        new GlobalPeriodCloseNoticeCodeLengthRule(80),
                        new GlobalPeriodCloseNoticeMarginRangeRule(2.1, 2503.4))));
    }
}
