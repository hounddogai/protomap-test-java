package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public final class FilingSegmentRules {
    private FilingSegmentRules() {}

    public static FilingSegmentValidator defaultFilingSegmentValidator() {
        return new FilingSegmentValidator(
                new ArrayList<>(List.of(
                        new FilingSegmentCodeLengthRule(16),
                        new FilingSegmentCodePrefixRule("OPS"),
                        new FilingSegmentAllowedNameRule(new ArrayList<>(List.of("seasonal", "rolling"))))));
    }
}
