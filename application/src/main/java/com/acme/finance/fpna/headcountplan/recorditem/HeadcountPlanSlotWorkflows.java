package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanSlotWorkflows {
    private HeadcountPlanSlotWorkflows() {}

    public static HeadcountPlanSlotDesk newHeadcountPlanSlotDesk(HeadcountPlanSlotStore store, Clock clock) {
        return new HeadcountPlanSlotDesk(
                store,
                HeadcountPlanSlotRules.defaultHeadcountPlanSlotValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanSlotEngines.defaultHeadcountPlanSlotEngine());
    }
}
