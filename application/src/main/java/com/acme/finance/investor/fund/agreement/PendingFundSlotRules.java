package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PendingFundSlotRules {
    private PendingFundSlotRules() {}

    public static PendingFundSlotValidator defaultPendingFundSlotValidator() {
        return new PendingFundSlotValidator(
                new ArrayList<>(List.of(
                        new PendingFundSlotBookingDateRangeRule(80, 120),
                        new PendingFundSlotRequiredTimezoneRule("pending fund slot needs an entry"),
                        new PendingFundSlotRequiredCodeRule("pending fund slot needs this field"),
                        new PendingFundSlotCeilingRangeRule(4.0, 741.1))));
    }
}
