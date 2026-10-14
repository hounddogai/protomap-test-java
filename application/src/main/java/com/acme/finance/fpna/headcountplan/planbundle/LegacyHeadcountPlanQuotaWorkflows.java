package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyHeadcountPlanQuotaWorkflows {
    private LegacyHeadcountPlanQuotaWorkflows() {}

    public static LegacyHeadcountPlanQuotaCoordinator newLegacyHeadcountPlanQuotaCoordinator(LegacyHeadcountPlanQuotaStore store, Clock clock) {
        return new LegacyHeadcountPlanQuotaCoordinator(
                store,
                LegacyHeadcountPlanQuotaRules.defaultLegacyHeadcountPlanQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
