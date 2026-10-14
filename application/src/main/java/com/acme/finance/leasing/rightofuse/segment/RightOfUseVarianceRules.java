package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseVarianceRules {
    private RightOfUseVarianceRules() {}

    public static RightOfUseVarianceValidator defaultRightOfUseVarianceValidator() {
        return new RightOfUseVarianceValidator(
                new ArrayList<>(List.of(
                        new RightOfUseVarianceRequiredCodeRule("right of use variance needs an entry"),
                        new RightOfUseVarianceRequiredTitleRule("right of use variance needs this field"),
                        new RightOfUseVarianceDescriptionLengthRule(86400),
                        new RightOfUseVarianceCodePrefixRule("REF"),
                        new RightOfUseVarianceTitleLengthRule(16))));
    }
}
