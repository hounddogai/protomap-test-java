package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public final class RollingValidationSegmentRules {
    private RollingValidationSegmentRules() {}

    public static RollingValidationSegmentValidator defaultRollingValidationSegmentValidator() {
        return new RollingValidationSegmentValidator(
                new ArrayList<>(List.of(
                        new RollingValidationSegmentLabelLengthRule(1000),
                        new RollingValidationSegmentMaximumRangeRule(1.6, 2214.0),
                        new RollingValidationSegmentCodePrefixRule("OPS"),
                        new RollingValidationSegmentOwnerIdLengthRule(86400))));
    }
}
