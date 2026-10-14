package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public final class CappedNavGroupRules {
    private CappedNavGroupRules() {}

    public static CappedNavGroupValidator defaultCappedNavGroupValidator() {
        return new CappedNavGroupValidator(
                new ArrayList<>(List.of(
                        new CappedNavGroupRequiredNameRule("capped nav group needs this field"),
                        new CappedNavGroupCapacityRangeRule(120, 255),
                        new CappedNavGroupSegmentLengthRule(120),
                        new CappedNavGroupAllowedNameRule(new ArrayList<>()),
                        new CappedNavGroupExposureRangeRule(7.2, 1000.9),
                        new CappedNavGroupNameLengthRule(3600))));
    }
}
