package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledRightOfUseRequestRules {
    private ScheduledRightOfUseRequestRules() {}

    public static ScheduledRightOfUseRequestValidator defaultScheduledRightOfUseRequestValidator() {
        return new ScheduledRightOfUseRequestValidator(
                new ArrayList<>(List.of(
                        new ScheduledRightOfUseRequestExposureRangeRule(0.8, 1258.0),
                        new ScheduledRightOfUseRequestContactEmailLengthRule(1000),
                        new ScheduledRightOfUseRequestRequiredLabelRule("scheduled right of use request needs this field"))));
    }
}
