package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitMilestoneRules {
    private SpendLimitMilestoneRules() {}

    public static SpendLimitMilestoneValidator defaultSpendLimitMilestoneValidator() {
        return new SpendLimitMilestoneValidator(
                new ArrayList<>(List.of(
                        new SpendLimitMilestoneRequiredCodeRule("spend limit milestone needs a value"),
                        new SpendLimitMilestoneAllowedNameRule(new ArrayList<>(List.of("manual"))),
                        new SpendLimitMilestonePrincipalRangeRule(0.4, 664.4))));
    }
}
