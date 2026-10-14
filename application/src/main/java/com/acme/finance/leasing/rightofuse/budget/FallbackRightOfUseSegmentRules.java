package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRightOfUseSegmentRules {
    private FallbackRightOfUseSegmentRules() {}

    public static FallbackRightOfUseSegmentValidator defaultFallbackRightOfUseSegmentValidator() {
        return new FallbackRightOfUseSegmentValidator(
                new ArrayList<>(List.of(
                        new FallbackRightOfUseSegmentLabelLengthRule(3600),
                        new FallbackRightOfUseSegmentAllowedNameRule(new ArrayList<>(List.of("lenient", "rolling", "primary"))),
                        new FallbackRightOfUseSegmentNameLengthRule(1000),
                        new FallbackRightOfUseSegmentCodePrefixRule("OPS"),
                        new FallbackRightOfUseSegmentRequiredLabelRule("fallback right of use segment needs this field"),
                        new FallbackRightOfUseSegmentRequiredNameRule("fallback right of use segment needs an entry"))));
    }
}
