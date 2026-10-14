package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public final class LenientTemplateMilestoneRules {
    private LenientTemplateMilestoneRules() {}

    public static LenientTemplateMilestoneValidator defaultLenientTemplateMilestoneValidator() {
        return new LenientTemplateMilestoneValidator(
                new ArrayList<>(List.of(
                        new LenientTemplateMilestoneCodePrefixRule("ACM"),
                        new LenientTemplateMilestoneVisibleGuardRule(255),
                        new LenientTemplateMilestoneVersionRangeRule(32, 1000))));
    }
}
