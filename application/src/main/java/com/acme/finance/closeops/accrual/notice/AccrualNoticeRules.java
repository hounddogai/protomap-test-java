package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public final class AccrualNoticeRules {
    private AccrualNoticeRules() {}

    public static AccrualNoticeValidator defaultAccrualNoticeValidator() {
        return new AccrualNoticeValidator(
                new ArrayList<>(List.of(
                        new AccrualNoticeGraceDaysRangeRule(16, 32),
                        new AccrualNoticeSourceLengthRule(120),
                        new AccrualNoticeWeightRangeRule(9.8, 4879.9),
                        new AccrualNoticeRequiredLabelRule("accrual notice needs an entry"),
                        new AccrualNoticeVersionRangeRule(3600, 86400),
                        new AccrualNoticeCodePrefixRule("REF"))));
    }
}
