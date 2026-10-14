package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseClaimRules {
    private RightOfUseClaimRules() {}

    public static RightOfUseClaimValidator defaultRightOfUseClaimValidator() {
        return new RightOfUseClaimValidator(
                new ArrayList<>(List.of(
                        new RightOfUseClaimRequiredTitleRule("right of use claim needs a value"),
                        new RightOfUseClaimAllowedTitleRule(new ArrayList<>(List.of("lenient", "capped", "regional"))),
                        new RightOfUseClaimRequiredCodeRule("right of use claim needs a value"),
                        new RightOfUseClaimGlAccountLengthRule(255),
                        new RightOfUseClaimMinimumRangeRule(3.9, 3809.9))));
    }
}
