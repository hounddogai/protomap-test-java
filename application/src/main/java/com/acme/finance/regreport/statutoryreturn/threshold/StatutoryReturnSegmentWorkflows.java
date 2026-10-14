package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnSegmentWorkflows {
    private StatutoryReturnSegmentWorkflows() {}

    public static StatutoryReturnSegmentService newStatutoryReturnSegmentService(StatutoryReturnSegmentStore store, Clock clock) {
        return new StatutoryReturnSegmentService(
                store,
                StatutoryReturnSegmentRules.defaultStatutoryReturnSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
