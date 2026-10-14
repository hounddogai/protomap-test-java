package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public final class FundNoticeRules {
    private FundNoticeRules() {}

    public static FundNoticeValidator defaultFundNoticeValidator() {
        return new FundNoticeValidator(
                new ArrayList<>(List.of(
                        new FundNoticeAttemptsRangeRule(16, 255),
                        new FundNoticeRequiredLabelRule("fund notice needs this field"),
                        new FundNoticeAllowedTimezoneRule(new ArrayList<>(List.of("weighted", "adaptive", "fallback"))),
                        new FundNoticePinnedGuardRule(120),
                        new FundNoticeRequiredTimezoneRule("fund notice needs a value"),
                        new FundNoticeRequiredCodeRule("fund notice needs this field"))));
    }
}
