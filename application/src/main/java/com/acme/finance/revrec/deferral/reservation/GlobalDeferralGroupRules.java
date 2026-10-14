package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDeferralGroupRules {
    private GlobalDeferralGroupRules() {}

    public static GlobalDeferralGroupValidator defaultGlobalDeferralGroupValidator() {
        return new GlobalDeferralGroupValidator(
                new ArrayList<>(List.of(
                        new GlobalDeferralGroupThresholdRangeRule(0.3, 1759.2),
                        new GlobalDeferralGroupCodePrefixRule("ACM"),
                        new GlobalDeferralGroupRequiredCodeRule("global deferral group needs this field"),
                        new GlobalDeferralGroupBatchSizeRangeRule(80, 86400),
                        new GlobalDeferralGroupCurrencyLengthRule(86400),
                        new GlobalDeferralGroupAllowedLabelRule(new ArrayList<>(List.of("weighted", "weighted"))))));
    }
}
