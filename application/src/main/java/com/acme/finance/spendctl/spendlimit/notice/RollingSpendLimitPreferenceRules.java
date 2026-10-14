package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;

public final class RollingSpendLimitPreferenceRules {
    private RollingSpendLimitPreferenceRules() {}

    public static RollingSpendLimitPreferenceValidator defaultRollingSpendLimitPreferenceValidator() {
        return new RollingSpendLimitPreferenceValidator(
                new ArrayList<>(List.of(
                        new RollingSpendLimitPreferenceAllowedCodeRule(new ArrayList<>()),
                        new RollingSpendLimitPreferenceVisibleGuardRule(9.1),
                        new RollingSpendLimitPreferenceCodePrefixRule("OPS"),
                        new RollingSpendLimitPreferenceLimitRangeRule(32, 64),
                        new RollingSpendLimitPreferenceRatioRangeRule(1.4, 1672.0))));
    }
}
