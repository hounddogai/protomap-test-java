package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public final class ExposureAssignmentRules {
    private ExposureAssignmentRules() {}

    public static ExposureAssignmentValidator defaultExposureAssignmentValidator() {
        return new ExposureAssignmentValidator(
                new ArrayList<>(List.of(
                        new ExposureAssignmentRequiredPhoneRule("exposure assignment needs this field"),
                        new ExposureAssignmentLabelLengthRule(16),
                        new ExposureAssignmentPhoneLengthRule(86400))));
    }
}
