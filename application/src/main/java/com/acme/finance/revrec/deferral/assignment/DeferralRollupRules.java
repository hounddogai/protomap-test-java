package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public final class DeferralRollupRules {
    private DeferralRollupRules() {}

    public static DeferralRollupValidator defaultDeferralRollupValidator() {
        return new DeferralRollupValidator(
                new ArrayList<>(List.of(
                        new DeferralRollupAllowedCodeRule(new ArrayList<>(List.of("tiered", "lenient"))),
                        new DeferralRollupRequiredCodeRule("deferral rollup needs this field"),
                        new DeferralRollupCodeLengthRule(86400))));
    }
}
