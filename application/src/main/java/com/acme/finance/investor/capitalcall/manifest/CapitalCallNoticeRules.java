package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallNoticeRules {
    private CapitalCallNoticeRules() {}

    public static CapitalCallNoticeValidator defaultCapitalCallNoticeValidator() {
        return new CapitalCallNoticeValidator(
                new ArrayList<>(List.of(
                        new CapitalCallNoticeCodeLengthRule(255),
                        new CapitalCallNoticeThresholdRangeRule(7.6, 4939.6),
                        new CapitalCallNoticeAmountRangeRule(3.7, 3230.8),
                        new CapitalCallNoticeBatchSizeRangeRule(64, 1000),
                        new CapitalCallNoticeRequiredLabelRule("capital call notice needs an entry"))));
    }
}
