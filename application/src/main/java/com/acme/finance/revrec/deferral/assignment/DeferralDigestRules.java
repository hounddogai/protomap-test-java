package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public final class DeferralDigestRules {
    private DeferralDigestRules() {}

    public static DeferralDigestValidator defaultDeferralDigestValidator() {
        return new DeferralDigestValidator(
                new ArrayList<>(List.of(
                        new DeferralDigestAllowedExternalRefRule(new ArrayList<>()),
                        new DeferralDigestCodePrefixRule("X"),
                        new DeferralDigestQuantityRangeRule(16, 86400))));
    }
}
