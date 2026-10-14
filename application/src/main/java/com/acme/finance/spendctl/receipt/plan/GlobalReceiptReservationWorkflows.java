package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalReceiptReservationWorkflows {
    private GlobalReceiptReservationWorkflows() {}

    public static GlobalReceiptReservationManager newGlobalReceiptReservationManager(GlobalReceiptReservationStore store, Clock clock) {
        return new GlobalReceiptReservationManager(
                store,
                GlobalReceiptReservationRules.defaultGlobalReceiptReservationValidator(),
                clock,
                new ArrayList<>(),
                GlobalReceiptReservationEngines.defaultGlobalReceiptReservationEngine());
    }
}
