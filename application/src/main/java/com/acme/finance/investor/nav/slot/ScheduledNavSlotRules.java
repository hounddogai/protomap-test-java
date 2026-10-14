package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledNavSlotRules {
    private ScheduledNavSlotRules() {}

    public static ScheduledNavSlotValidator defaultScheduledNavSlotValidator() {
        return new ScheduledNavSlotValidator(
                new ArrayList<>(List.of(
                        new ScheduledNavSlotNameLengthRule(80),
                        new ScheduledNavSlotRequiredLabelRule("scheduled nav slot needs a value"),
                        new ScheduledNavSlotRequiredCodeRule("scheduled nav slot needs a value"),
                        new ScheduledNavSlotRequiredCurrencyRule("scheduled nav slot needs a value"),
                        new ScheduledNavSlotLimitRangeRule(16, 80),
                        new ScheduledNavSlotCurrencyLengthRule(120))));
    }
}
