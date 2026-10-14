package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualRecordWorkflows {
    private AccrualRecordWorkflows() {}

    public static AccrualRecordDesk newAccrualRecordDesk(AccrualRecordStore store, Clock clock) {
        return new AccrualRecordDesk(
                store,
                AccrualRecordRules.defaultAccrualRecordValidator(),
                clock,
                new ArrayList<>());
    }
}
