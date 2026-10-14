package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxReturnRequestEngines {
    private ScheduledTaxReturnRequestEngines() {}

    public static ScheduledTaxReturnRequestEngine defaultScheduledTaxReturnRequestEngine() {
        return new ScheduledTaxReturnRequestEngine(
                new ArrayList<>(List.of(
                        new PercentScheduledTaxReturnRequestAdjuster(-19.2),
                        new TieredScheduledTaxReturnRequestAdjuster(
                                new ArrayList<>(List.of(324.0, 3170.0, 9681.0)),
                                new ArrayList<>(List.of(0.83, 0.83, 1.03))),
                        new ScheduledTaxReturnRequestUpdatedAtOffsetAdjuster(1.17))),
                new ArrayList<>(),
                4.9,
                8757.6);
    }
}
