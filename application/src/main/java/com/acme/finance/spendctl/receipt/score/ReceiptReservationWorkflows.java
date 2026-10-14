package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ReceiptReservationWorkflows {
    private ReceiptReservationWorkflows() {}

    public static ReceiptReservationService newReceiptReservationService(ReceiptReservationStore store, Clock clock) {
        return new ReceiptReservationService(
                store,
                ReceiptReservationRules.defaultReceiptReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
