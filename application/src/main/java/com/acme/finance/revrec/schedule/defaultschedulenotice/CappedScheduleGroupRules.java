package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public final class CappedScheduleGroupRules {
    private CappedScheduleGroupRules() {}

    public static CappedScheduleGroupValidator defaultCappedScheduleGroupValidator() {
        return new CappedScheduleGroupValidator(
                new ArrayList<>(List.of(
                        new CappedScheduleGroupCodePrefixRule("REF"),
                        new CappedScheduleGroupRequiredTitleRule("capped schedule group needs an entry"),
                        new CappedScheduleGroupRequiredCodeRule("capped schedule group needs a value"),
                        new CappedScheduleGroupCodeLengthRule(120),
                        new CappedScheduleGroupTitleLengthRule(3600),
                        new CappedScheduleGroupVisibleGuardRule(0.3))));
    }
}
