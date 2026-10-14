package com.acme.finance.revrec.deferral.allocation;

import java.util.ArrayList;
import java.util.List;

public final class DeferralAllocationRules {
    private DeferralAllocationRules() {}

    public static DeferralAllocationValidator defaultDeferralAllocationValidator() {
        return new DeferralAllocationValidator(
                new ArrayList<>(List.of(
                        new DeferralAllocationTitleLengthRule(3600),
                        new DeferralAllocationAllowedCodeRule(new ArrayList<>(List.of("global", "global", "weighted"))),
                        new DeferralAllocationValueDateRangeRule(16, 120),
                        new DeferralAllocationQuantityRangeRule(16, 64),
                        new DeferralAllocationCodeLengthRule(64))));
    }
}
