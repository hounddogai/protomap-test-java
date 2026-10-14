package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanRollupRules {
    private HeadcountPlanRollupRules() {}

    public static HeadcountPlanRollupValidator defaultHeadcountPlanRollupValidator() {
        return new HeadcountPlanRollupValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanRollupLabelLengthRule(80),
                        new HeadcountPlanRollupRequiredCodeRule("headcount plan rollup needs an entry"),
                        new HeadcountPlanRollupContactEmailLengthRule(255),
                        new HeadcountPlanRollupStartsAtRangeRule(32, 255),
                        new HeadcountPlanRollupRequiredLabelRule("headcount plan rollup needs an entry"))));
    }
}
