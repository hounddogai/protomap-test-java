package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanOverrideRules {
    private HeadcountPlanOverrideRules() {}

    public static HeadcountPlanOverrideValidator defaultHeadcountPlanOverrideValidator() {
        return new HeadcountPlanOverrideValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanOverrideRequiredGlAccountRule("headcount plan override needs an entry"),
                        new HeadcountPlanOverrideNameLengthRule(16),
                        new HeadcountPlanOverrideCodePrefixRule("ACM"))));
    }
}
