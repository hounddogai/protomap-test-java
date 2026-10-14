package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralReservationWorkflows {
    private DeferralReservationWorkflows() {}

    public static DeferralReservationService newDeferralReservationService(DeferralReservationStore store, Clock clock, Registry flags) {
        return new DeferralReservationService(
                store,
                DeferralReservationRules.defaultDeferralReservationValidator(),
                clock,
                new ArrayList<>(),
                DeferralReservationEngines.defaultDeferralReservationEngine(flags));
    }
}
