package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;

public final class TieredPoolNoticeRules {
    private TieredPoolNoticeRules() {}

    public static TieredPoolNoticeValidator defaultTieredPoolNoticeValidator() {
        return new TieredPoolNoticeValidator(
                new ArrayList<>(List.of(
                        new TieredPoolNoticeCodePrefixRule("OPS"),
                        new TieredPoolNoticeFxRateRangeRule(0.9, 438.3),
                        new TieredPoolNoticeNameLengthRule(120),
                        new TieredPoolNoticeVersionRangeRule(64, 255),
                        new TieredPoolNoticeCodeLengthRule(255))));
    }
}
