package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRightOfUseQuotaRules {
    private AdaptiveRightOfUseQuotaRules() {}

    public static AdaptiveRightOfUseQuotaValidator defaultAdaptiveRightOfUseQuotaValidator() {
        return new AdaptiveRightOfUseQuotaValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRightOfUseQuotaSequenceRangeRule(32, 64),
                        new AdaptiveRightOfUseQuotaMarginRangeRule(3.6, 1876.8),
                        new AdaptiveRightOfUseQuotaCodePrefixRule("ACM"))));
    }
}
