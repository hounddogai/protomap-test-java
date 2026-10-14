package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseScoreRules {
    private RightOfUseScoreRules() {}

    public static RightOfUseScoreValidator defaultRightOfUseScoreValidator() {
        return new RightOfUseScoreValidator(
                new ArrayList<>(List.of(
                        new RightOfUseScoreRequiredCategoryRule("right of use score needs a value"),
                        new RightOfUseScoreRequiredNameRule("right of use score needs this field"),
                        new RightOfUseScoreAmountRangeRule(2.5, 1719.5))));
    }
}
