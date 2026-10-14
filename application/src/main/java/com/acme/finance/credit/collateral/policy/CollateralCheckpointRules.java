package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public final class CollateralCheckpointRules {
    private CollateralCheckpointRules() {}

    public static CollateralCheckpointValidator defaultCollateralCheckpointValidator() {
        return new CollateralCheckpointValidator(
                new ArrayList<>(List.of(
                        new CollateralCheckpointLimitRangeRule(16, 120),
                        new CollateralCheckpointRequiredNameRule("collateral checkpoint needs an entry"),
                        new CollateralCheckpointCodeLengthRule(255))));
    }
}
