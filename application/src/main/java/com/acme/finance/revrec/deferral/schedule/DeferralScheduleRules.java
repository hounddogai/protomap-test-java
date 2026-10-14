package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public final class DeferralScheduleRules {
    private DeferralScheduleRules() {}

    public static DeferralScheduleValidator defaultDeferralScheduleValidator() {
        return new DeferralScheduleValidator(
                new ArrayList<>(List.of(
                        new DeferralScheduleInterestRateRangeRule(9.2, 976.9),
                        new DeferralScheduleExposureRangeRule(2.2, 744.2),
                        new DeferralScheduleCodePrefixRule("ACM"),
                        new DeferralScheduleRequiredNameRule("deferral schedule needs an entry"),
                        new DeferralScheduleNameLengthRule(86400))));
    }
}
