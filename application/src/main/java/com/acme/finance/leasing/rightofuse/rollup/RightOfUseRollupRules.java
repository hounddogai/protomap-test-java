package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseRollupRules {
    private RightOfUseRollupRules() {}

    public static RightOfUseRollupValidator defaultRightOfUseRollupValidator() {
        return new RightOfUseRollupValidator(
                new ArrayList<>(List.of(
                        new RightOfUseRollupSourceLengthRule(32),
                        new RightOfUseRollupRequiredCodeRule("right of use rollup needs an entry"),
                        new RightOfUseRollupRequiredLabelRule("right of use rollup needs a value"),
                        new RightOfUseRollupCodePrefixRule("X"))));
    }
}
