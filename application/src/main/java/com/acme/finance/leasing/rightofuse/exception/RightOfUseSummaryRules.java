package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseSummaryRules {
    private RightOfUseSummaryRules() {}

    public static RightOfUseSummaryValidator defaultRightOfUseSummaryValidator() {
        return new RightOfUseSummaryValidator(
                new ArrayList<>(List.of(
                        new RightOfUseSummaryNameLengthRule(1000),
                        new RightOfUseSummaryRequiredCountryRule("right of use summary needs a value"),
                        new RightOfUseSummaryCountryLengthRule(3600),
                        new RightOfUseSummaryCodePrefixRule("ACM"),
                        new RightOfUseSummaryRequiredLabelRule("right of use summary needs a value"),
                        new RightOfUseSummaryLabelLengthRule(32))));
    }
}
