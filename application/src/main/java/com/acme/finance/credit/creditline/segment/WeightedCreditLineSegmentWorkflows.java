package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedCreditLineSegmentWorkflows {
    private WeightedCreditLineSegmentWorkflows() {}

    public static WeightedCreditLineSegmentDesk newWeightedCreditLineSegmentDesk(WeightedCreditLineSegmentStore store, Clock clock) {
        return new WeightedCreditLineSegmentDesk(
                store,
                WeightedCreditLineSegmentRules.defaultWeightedCreditLineSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
