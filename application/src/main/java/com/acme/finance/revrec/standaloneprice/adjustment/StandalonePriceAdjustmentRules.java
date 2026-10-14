package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceAdjustmentRules {
    private StandalonePriceAdjustmentRules() {}

    public static StandalonePriceAdjustmentValidator defaultStandalonePriceAdjustmentValidator() {
        return new StandalonePriceAdjustmentValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceAdjustmentRequiredFiscalPeriodRule("standalone price adjustment needs an entry"),
                        new StandalonePriceAdjustmentBatchSizeRangeRule(16, 120),
                        new StandalonePriceAdjustmentRequiredLabelRule("standalone price adjustment needs this field"))));
    }
}
