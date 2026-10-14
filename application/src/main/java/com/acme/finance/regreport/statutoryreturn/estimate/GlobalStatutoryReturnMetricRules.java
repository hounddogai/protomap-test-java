package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public final class GlobalStatutoryReturnMetricRules {
    private GlobalStatutoryReturnMetricRules() {}

    public static GlobalStatutoryReturnMetricValidator defaultGlobalStatutoryReturnMetricValidator() {
        return new GlobalStatutoryReturnMetricValidator(
                new ArrayList<>(List.of(
                        new GlobalStatutoryReturnMetricCodePrefixRule("OPS"),
                        new GlobalStatutoryReturnMetricLabelLengthRule(32),
                        new GlobalStatutoryReturnMetricRequiredSegmentRule("global statutory return metric needs an entry"))));
    }
}
