package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public final class GlobalRightOfUseMilestoneRules {
    private GlobalRightOfUseMilestoneRules() {}

    public static GlobalRightOfUseMilestoneValidator defaultGlobalRightOfUseMilestoneValidator() {
        return new GlobalRightOfUseMilestoneValidator(
                new ArrayList<>(List.of(
                        new GlobalRightOfUseMilestoneCapacityRangeRule(80, 120),
                        new GlobalRightOfUseMilestoneNotesLengthRule(255),
                        new GlobalRightOfUseMilestoneRequiredNotesRule("global right of use milestone needs this field"))));
    }
}
