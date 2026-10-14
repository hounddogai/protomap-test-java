package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseSegmentRules {
    private RightOfUseSegmentRules() {}

    public static RightOfUseSegmentValidator defaultRightOfUseSegmentValidator() {
        return new RightOfUseSegmentValidator(
                new ArrayList<>(List.of(
                        new RightOfUseSegmentLabelLengthRule(16),
                        new RightOfUseSegmentRequiredEntityCodeRule("right of use segment needs an entry"),
                        new RightOfUseSegmentRequiredCodeRule("right of use segment needs an entry"),
                        new RightOfUseSegmentEntityCodeLengthRule(86400))));
    }
}
