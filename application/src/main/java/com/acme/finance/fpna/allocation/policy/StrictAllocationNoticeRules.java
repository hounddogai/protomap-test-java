package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public final class StrictAllocationNoticeRules {
    private StrictAllocationNoticeRules() {}

    public static StrictAllocationNoticeValidator defaultStrictAllocationNoticeValidator() {
        return new StrictAllocationNoticeValidator(
                new ArrayList<>(List.of(
                        new StrictAllocationNoticeRequiredLabelRule("strict allocation notice needs a value"),
                        new StrictAllocationNoticeDurationMinutesRangeRule(32, 3600),
                        new StrictAllocationNoticeCodePrefixRule("X"),
                        new StrictAllocationNoticeFiscalPeriodLengthRule(32),
                        new StrictAllocationNoticeRequiredFiscalPeriodRule("strict allocation notice needs a value"))));
    }
}
