package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public final class SweepNoticeRules {
    private SweepNoticeRules() {}

    public static SweepNoticeValidator defaultSweepNoticeValidator() {
        return new SweepNoticeValidator(
                new ArrayList<>(List.of(
                        new SweepNoticeCodeLengthRule(64),
                        new SweepNoticeRequiredContactEmailRule("sweep notice needs this field"),
                        new SweepNoticeBudgetRangeRule(9.9, 4199.6),
                        new SweepNoticeRequiredCodeRule("sweep notice needs an entry"))));
    }
}
