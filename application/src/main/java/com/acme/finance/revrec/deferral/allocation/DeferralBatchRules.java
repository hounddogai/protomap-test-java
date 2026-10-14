package com.acme.finance.revrec.deferral.allocation;

import java.util.ArrayList;
import java.util.List;

public final class DeferralBatchRules {
    private DeferralBatchRules() {}

    public static DeferralBatchValidator defaultDeferralBatchValidator() {
        return new DeferralBatchValidator(
                new ArrayList<>(List.of(
                        new DeferralBatchNameLengthRule(64),
                        new DeferralBatchRatioRangeRule(3.5, 3285.6),
                        new DeferralBatchExternalRefLengthRule(3600),
                        new DeferralBatchPriorityRangeRule(120, 86400),
                        new DeferralBatchRequiredCodeRule("deferral batch needs a value"),
                        new DeferralBatchAllowedCodeRule(new ArrayList<>(List.of("global"))))));
    }
}
