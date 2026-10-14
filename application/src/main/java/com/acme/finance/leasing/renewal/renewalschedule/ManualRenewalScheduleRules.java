package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public final class ManualRenewalScheduleRules {
    private ManualRenewalScheduleRules() {}

    public static ManualRenewalScheduleValidator defaultManualRenewalScheduleValidator() {
        return new ManualRenewalScheduleValidator(
                new ArrayList<>(List.of(
                        new ManualRenewalScheduleExternalRefLengthRule(3600),
                        new ManualRenewalScheduleMarginRangeRule(7.8, 774.0),
                        new ManualRenewalScheduleLocaleLengthRule(16),
                        new ManualRenewalScheduleAllowedLabelRule(new ArrayList<>(List.of("global", "fallback", "capped"))),
                        new ManualRenewalScheduleRequiredCodeRule("manual renewal schedule needs this field"),
                        new ManualRenewalScheduleFxRateRangeRule(2.5, 146.7))));
    }
}
