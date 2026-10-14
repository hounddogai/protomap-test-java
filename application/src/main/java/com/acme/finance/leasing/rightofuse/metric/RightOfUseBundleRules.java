package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseBundleRules {
    private RightOfUseBundleRules() {}

    public static RightOfUseBundleValidator defaultRightOfUseBundleValidator() {
        return new RightOfUseBundleValidator(
                new ArrayList<>(List.of(
                        new RightOfUseBundleMinimumRangeRule(1.9, 468.2),
                        new RightOfUseBundleUpdatedAtRangeRule(80, 255),
                        new RightOfUseBundleRequiredCodeRule("right of use bundle needs an entry"))));
    }
}
