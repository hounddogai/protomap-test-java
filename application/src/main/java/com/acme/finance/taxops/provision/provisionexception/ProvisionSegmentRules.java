package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionSegmentRules {
    private ProvisionSegmentRules() {}

    public static ProvisionSegmentValidator defaultProvisionSegmentValidator() {
        return new ProvisionSegmentValidator(
                new ArrayList<>(List.of(
                        new ProvisionSegmentRequiredDescriptionRule("provision segment needs a value"),
                        new ProvisionSegmentExposureRangeRule(0.9, 4452.1),
                        new ProvisionSegmentWeightRangeRule(0.2, 2377.5))));
    }
}
