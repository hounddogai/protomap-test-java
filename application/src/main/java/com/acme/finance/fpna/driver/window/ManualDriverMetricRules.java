package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public final class ManualDriverMetricRules {
    private ManualDriverMetricRules() {}

    public static ManualDriverMetricValidator defaultManualDriverMetricValidator() {
        return new ManualDriverMetricValidator(
                new ArrayList<>(List.of(
                        new ManualDriverMetricCategoryLengthRule(80),
                        new ManualDriverMetricExposureRangeRule(5.9, 163.1),
                        new ManualDriverMetricLabelLengthRule(80),
                        new ManualDriverMetricAllowedCodeRule(new ArrayList<>()))));
    }
}
