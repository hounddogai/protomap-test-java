package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CollateralRecordRules {
    private CollateralRecordRules() {}

    public static CollateralRecordValidator defaultCollateralRecordValidator() {
        return new CollateralRecordValidator(
                new ArrayList<>(List.of(
                        new CollateralRecordVisibleGuardRule(16),
                        new CollateralRecordRequiredUnitRule("collateral record needs an entry"),
                        new CollateralRecordRequiredLabelRule("collateral record needs a value"))));
    }
}
