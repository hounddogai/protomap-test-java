package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePoolSlotRules {
    private AdaptivePoolSlotRules() {}

    public static AdaptivePoolSlotValidator defaultAdaptivePoolSlotValidator() {
        return new AdaptivePoolSlotValidator(
                new ArrayList<>(List.of(
                        new AdaptivePoolSlotRequiredNameRule("adaptive pool slot needs this field"),
                        new AdaptivePoolSlotBudgetRangeRule(4.6, 157.8),
                        new AdaptivePoolSlotFiscalPeriodLengthRule(255),
                        new AdaptivePoolSlotScoreRangeRule(3.6, 4051.6),
                        new AdaptivePoolSlotQuantityRangeRule(1000, 3600),
                        new AdaptivePoolSlotCodeLengthRule(86400))));
    }
}
