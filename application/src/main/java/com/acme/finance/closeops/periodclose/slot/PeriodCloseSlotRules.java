package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseSlotRules {
    private PeriodCloseSlotRules() {}

    public static PeriodCloseSlotValidator defaultPeriodCloseSlotValidator() {
        return new PeriodCloseSlotValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseSlotNameLengthRule(1000),
                        new PeriodCloseSlotVisibleGuardRule(1.4),
                        new PeriodCloseSlotAllowedNameRule(new ArrayList<>()),
                        new PeriodCloseSlotCeilingRangeRule(8.7, 2728.3))));
    }
}
