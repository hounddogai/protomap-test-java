package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public final class PendingStandalonePriceMetricRules {
    private PendingStandalonePriceMetricRules() {}

    public static PendingStandalonePriceMetricValidator defaultPendingStandalonePriceMetricValidator() {
        return new PendingStandalonePriceMetricValidator(
                new ArrayList<>(List.of(
                        new PendingStandalonePriceMetricTitleLengthRule(32),
                        new PendingStandalonePriceMetricAllowedUnitRule(
                                new ArrayList<>(List.of("rolling", "pending", "legacy"))),
                        new PendingStandalonePriceMetricCostCenterLengthRule(255))));
    }
}
