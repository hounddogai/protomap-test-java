package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public final class PoolNoticeRules {
    private PoolNoticeRules() {}

    public static PoolNoticeValidator defaultPoolNoticeValidator() {
        return new PoolNoticeValidator(
                new ArrayList<>(List.of(
                        new PoolNoticeRequiredLocaleRule("pool notice needs an entry"),
                        new PoolNoticeWeightRangeRule(3.7, 2250.9),
                        new PoolNoticeLabelLengthRule(86400),
                        new PoolNoticeCapacityRangeRule(16, 32),
                        new PoolNoticeRequiredCodeRule("pool notice needs this field"),
                        new PoolNoticeCodePrefixRule("Q"))));
    }
}
