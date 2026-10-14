package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseEntryRules {
    private RightOfUseEntryRules() {}

    public static RightOfUseEntryValidator defaultRightOfUseEntryValidator() {
        return new RightOfUseEntryValidator(
                new ArrayList<>(List.of(
                        new RightOfUseEntryRatioRangeRule(8.1, 3584.7),
                        new RightOfUseEntryCodePrefixRule("REF"),
                        new RightOfUseEntryScoreRangeRule(3.5, 3859.6),
                        new RightOfUseEntryRequiredCodeRule("right of use entry needs an entry"),
                        new RightOfUseEntryRequiredFiscalPeriodRule("right of use entry needs a value"))));
    }
}
