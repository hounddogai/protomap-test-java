package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitAssignmentRules {
    private SpendLimitAssignmentRules() {}

    public static SpendLimitAssignmentValidator defaultSpendLimitAssignmentValidator() {
        return new SpendLimitAssignmentValidator(
                new ArrayList<>(List.of(
                        new SpendLimitAssignmentRequiredSourceRule("spend limit assignment needs an entry"),
                        new SpendLimitAssignmentRequiredCodeRule("spend limit assignment needs an entry"),
                        new SpendLimitAssignmentRequiredNotesRule("spend limit assignment needs an entry"))));
    }
}
