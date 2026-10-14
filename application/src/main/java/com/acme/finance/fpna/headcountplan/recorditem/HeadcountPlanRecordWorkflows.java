package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class HeadcountPlanRecordWorkflows {
    private HeadcountPlanRecordWorkflows() {}

    public static HeadcountPlanRecordCoordinator newHeadcountPlanRecordCoordinator(HeadcountPlanRecordStore store, Clock clock, Registry flags) {
        return new HeadcountPlanRecordCoordinator(
                store,
                HeadcountPlanRecordRules.defaultHeadcountPlanRecordValidator(),
                clock,
                new ArrayList<>(),
                HeadcountPlanRecordEngines.defaultHeadcountPlanRecordEngine(flags));
    }
}
