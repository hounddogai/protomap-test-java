package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyReceiptReservationWorkflows {
    private LegacyReceiptReservationWorkflows() {}

    public static LegacyReceiptReservationCoordinator newLegacyReceiptReservationCoordinator(LegacyReceiptReservationStore store, Clock clock) {
        return new LegacyReceiptReservationCoordinator(
                store,
                LegacyReceiptReservationRules.defaultLegacyReceiptReservationValidator(),
                clock,
                new ArrayList<>(),
                LegacyReceiptReservationEngines.defaultLegacyReceiptReservationEngine());
    }
}
