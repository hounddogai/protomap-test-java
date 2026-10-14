package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCollateralNoticeRules {
    private ScheduledCollateralNoticeRules() {}

    public static ScheduledCollateralNoticeValidator defaultScheduledCollateralNoticeValidator() {
        return new ScheduledCollateralNoticeValidator(
                new ArrayList<>(List.of(
                        new ScheduledCollateralNoticeCodeLengthRule(86400),
                        new ScheduledCollateralNoticeCodePrefixRule("Q"),
                        new ScheduledCollateralNoticeVersionRangeRule(16, 3600),
                        new ScheduledCollateralNoticeUpdatedAtRangeRule(64, 3600))));
    }
}
