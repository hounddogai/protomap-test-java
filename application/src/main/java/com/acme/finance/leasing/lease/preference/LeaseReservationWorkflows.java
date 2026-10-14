package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseReservationWorkflows {
    private LeaseReservationWorkflows() {}

    public static LeaseReservationService newLeaseReservationService(LeaseReservationStore store, Clock clock) {
        return new LeaseReservationService(
                store,
                LeaseReservationRules.defaultLeaseReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
