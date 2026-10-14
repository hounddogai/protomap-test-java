package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseMilestoneRules {
    private RightOfUseMilestoneRules() {}

    public static RightOfUseMilestoneValidator defaultRightOfUseMilestoneValidator() {
        return new RightOfUseMilestoneValidator(
                new ArrayList<>(List.of(
                        new RightOfUseMilestoneActiveGuardRule(3.0),
                        new RightOfUseMilestoneMarginRangeRule(9.7, 351.6),
                        new RightOfUseMilestoneAllowedTitleRule(new ArrayList<>()),
                        new RightOfUseMilestoneGraceDaysRangeRule(64, 120))));
    }
}
