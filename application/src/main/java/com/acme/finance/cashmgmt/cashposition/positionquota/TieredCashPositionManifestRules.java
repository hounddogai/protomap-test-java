package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public final class TieredCashPositionManifestRules {
    private TieredCashPositionManifestRules() {}

    public static TieredCashPositionManifestValidator defaultTieredCashPositionManifestValidator() {
        return new TieredCashPositionManifestValidator(
                new ArrayList<>(List.of(
                        new TieredCashPositionManifestRequiredLabelRule("tiered cash position manifest needs an entry"),
                        new TieredCashPositionManifestCapacityRangeRule(64, 120),
                        new TieredCashPositionManifestRequiredCodeRule("tiered cash position manifest needs this field"),
                        new TieredCashPositionManifestFxRateRangeRule(1.2, 3832.6),
                        new TieredCashPositionManifestRequiredDescriptionRule("tiered cash position manifest needs a value"))));
    }
}
