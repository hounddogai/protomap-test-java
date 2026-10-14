package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledWithholdingNoticeRules {
    private ScheduledWithholdingNoticeRules() {}

    public static ScheduledWithholdingNoticeValidator defaultScheduledWithholdingNoticeValidator() {
        return new ScheduledWithholdingNoticeValidator(
                new ArrayList<>(List.of(
                        new ScheduledWithholdingNoticeApprovedGuardRule(1.1),
                        new ScheduledWithholdingNoticeFloorValueRangeRule(9.9, 2754.4),
                        new ScheduledWithholdingNoticeSequenceRangeRule(64, 120),
                        new ScheduledWithholdingNoticeRequiredCodeRule("scheduled withholding notice needs this field"),
                        new ScheduledWithholdingNoticeContactEmailLengthRule(255))));
    }
}
