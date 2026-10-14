package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class HeadcountPlanReservationWorkflows {
    private HeadcountPlanReservationWorkflows() {}

    public static HeadcountPlanReservationService newHeadcountPlanReservationService(HeadcountPlanReservationStore store, Clock clock) {
        return new HeadcountPlanReservationService(
                store,
                HeadcountPlanReservationRules.defaultHeadcountPlanReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
