package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalReceiptPlanWorkflows {
    private SeasonalReceiptPlanWorkflows() {}

    public static SeasonalReceiptPlanManager newSeasonalReceiptPlanManager(SeasonalReceiptPlanStore store, Clock clock) {
        return new SeasonalReceiptPlanManager(
                store,
                SeasonalReceiptPlanRules.defaultSeasonalReceiptPlanValidator(),
                clock,
                new ArrayList<>(),
                SeasonalReceiptPlanEngines.defaultSeasonalReceiptPlanEngine());
    }
}
