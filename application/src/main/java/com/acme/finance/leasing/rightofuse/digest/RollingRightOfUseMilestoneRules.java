package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public final class RollingRightOfUseMilestoneRules {
    private RollingRightOfUseMilestoneRules() {}

    public static RollingRightOfUseMilestoneValidator defaultRollingRightOfUseMilestoneValidator() {
        return new RollingRightOfUseMilestoneValidator(
                new ArrayList<>(List.of(
                        new RollingRightOfUseMilestoneCodeLengthRule(32),
                        new RollingRightOfUseMilestoneReviewerLengthRule(1000),
                        new RollingRightOfUseMilestoneSourceLengthRule(255))));
    }
}
