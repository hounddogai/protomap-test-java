package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public final class RegionalDriverMilestoneRules {
    private RegionalDriverMilestoneRules() {}

    public static RegionalDriverMilestoneValidator defaultRegionalDriverMilestoneValidator() {
        return new RegionalDriverMilestoneValidator(
                new ArrayList<>(List.of(
                        new RegionalDriverMilestoneBudgetRangeRule(7.4, 4466.2),
                        new RegionalDriverMilestoneCodeLengthRule(16),
                        new RegionalDriverMilestoneCodePrefixRule("OPS"))));
    }
}
