package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDeferralBatchRules {
    private GlobalDeferralBatchRules() {}

    public static GlobalDeferralBatchValidator defaultGlobalDeferralBatchValidator() {
        return new GlobalDeferralBatchValidator(
                new ArrayList<>(List.of(
                        new GlobalDeferralBatchStartsAtRangeRule(120, 255),
                        new GlobalDeferralBatchLabelLengthRule(3600),
                        new GlobalDeferralBatchSegmentLengthRule(1000),
                        new GlobalDeferralBatchVisibleGuardRule(3600))));
    }
}
