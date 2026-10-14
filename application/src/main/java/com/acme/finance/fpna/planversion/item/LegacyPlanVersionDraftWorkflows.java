package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyPlanVersionDraftWorkflows {
    private LegacyPlanVersionDraftWorkflows() {}

    public static LegacyPlanVersionDraftService newLegacyPlanVersionDraftService(LegacyPlanVersionDraftStore store, Clock clock) {
        return new LegacyPlanVersionDraftService(
                store,
                LegacyPlanVersionDraftRules.defaultLegacyPlanVersionDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
