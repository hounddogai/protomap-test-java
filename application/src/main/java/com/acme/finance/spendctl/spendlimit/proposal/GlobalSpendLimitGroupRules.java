package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSpendLimitGroupRules {
    private GlobalSpendLimitGroupRules() {}

    public static GlobalSpendLimitGroupValidator defaultGlobalSpendLimitGroupValidator() {
        return new GlobalSpendLimitGroupValidator(
                new ArrayList<>(List.of(
                        new GlobalSpendLimitGroupRequiredLabelRule("global spend limit group needs an entry"),
                        new GlobalSpendLimitGroupExposureRangeRule(1.6, 1860.2),
                        new GlobalSpendLimitGroupLabelLengthRule(255),
                        new GlobalSpendLimitGroupCodeLengthRule(64),
                        new GlobalSpendLimitGroupRequiredCodeRule("global spend limit group needs a value"))));
    }
}
