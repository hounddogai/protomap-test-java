package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public final class TieredPoolAgreementRules {
    private TieredPoolAgreementRules() {}

    public static TieredPoolAgreementValidator defaultTieredPoolAgreementValidator() {
        return new TieredPoolAgreementValidator(
                new ArrayList<>(List.of(
                        new TieredPoolAgreementRatioRangeRule(9.5, 147.5),
                        new TieredPoolAgreementThresholdRangeRule(3.7, 2255.3),
                        new TieredPoolAgreementFloorValueRangeRule(1.9, 1737.0),
                        new TieredPoolAgreementNameLengthRule(3600),
                        new TieredPoolAgreementRequiredExternalRefRule("tiered pool agreement needs this field"),
                        new TieredPoolAgreementRequiredNameRule("tiered pool agreement needs a value"))));
    }
}
