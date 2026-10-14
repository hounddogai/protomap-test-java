package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseGroupRules {
    private RightOfUseGroupRules() {}

    public static RightOfUseGroupValidator defaultRightOfUseGroupValidator() {
        return new RightOfUseGroupValidator(
                new ArrayList<>(List.of(
                        new RightOfUseGroupCodePrefixRule("OPS"),
                        new RightOfUseGroupRequiredLabelRule("right of use group needs an entry"),
                        new RightOfUseGroupCreatedAtRangeRule(255, 1000),
                        new RightOfUseGroupRequiredCodeRule("right of use group needs an entry"))));
    }
}
