package com.acme.finance.fpna.planversion.proposal;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPlanVersionDigestRules {
    private PrimaryPlanVersionDigestRules() {}

    public static PrimaryPlanVersionDigestValidator defaultPrimaryPlanVersionDigestValidator() {
        return new PrimaryPlanVersionDigestValidator(
                new ArrayList<>(List.of(
                        new PrimaryPlanVersionDigestCodePrefixRule("ACM"),
                        new PrimaryPlanVersionDigestRequiredLabelRule("primary plan version digest needs a value"),
                        new PrimaryPlanVersionDigestRequiredGlAccountRule("primary plan version digest needs an entry"),
                        new PrimaryPlanVersionDigestCodeLengthRule(80),
                        new PrimaryPlanVersionDigestRequiredReviewerRule("primary plan version digest needs an entry"))));
    }
}
