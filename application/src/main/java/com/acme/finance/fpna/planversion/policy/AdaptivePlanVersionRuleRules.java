package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePlanVersionRuleRules {
    private AdaptivePlanVersionRuleRules() {}

    public static AdaptivePlanVersionRuleValidator defaultAdaptivePlanVersionRuleValidator() {
        return new AdaptivePlanVersionRuleValidator(
                new ArrayList<>(List.of(
                        new AdaptivePlanVersionRuleChecksumLengthRule(1000),
                        new AdaptivePlanVersionRuleAllowedLedgerCodeRule(new ArrayList<>(List.of("weighted", "legacy"))),
                        new AdaptivePlanVersionRuleCodeLengthRule(32),
                        new AdaptivePlanVersionRuleCodePrefixRule("OPS"))));
    }
}
