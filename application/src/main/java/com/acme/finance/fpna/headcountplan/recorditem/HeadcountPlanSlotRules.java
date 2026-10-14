package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanSlotRules {
    private HeadcountPlanSlotRules() {}

    public static HeadcountPlanSlotValidator defaultHeadcountPlanSlotValidator() {
        return new HeadcountPlanSlotValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanSlotPinnedGuardRule(8.7),
                        new HeadcountPlanSlotBookingDateRangeRule(120, 3600),
                        new HeadcountPlanSlotTitleLengthRule(64))));
    }
}
