package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseQuotaRules {
    private RightOfUseQuotaRules() {}

    public static RightOfUseQuotaValidator defaultRightOfUseQuotaValidator() {
        return new RightOfUseQuotaValidator(
                new ArrayList<>(List.of(
                        new RightOfUseQuotaRetriesRangeRule(255, 1000),
                        new RightOfUseQuotaRequiredSummaryRule("right of use quota needs an entry"),
                        new RightOfUseQuotaRequiredTitleRule("right of use quota needs an entry"),
                        new RightOfUseQuotaRequiredCodeRule("right of use quota needs an entry"),
                        new RightOfUseQuotaGraceDaysRangeRule(64, 1000),
                        new RightOfUseQuotaCodePrefixRule("Q"))));
    }
}
